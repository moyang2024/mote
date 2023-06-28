function MoStore(doc, options) {
    this._doc = doc;
    this._parseOptions = options;
    this._docJSDOMParser = this._doc.firstChild.__JSDOMParser__;
    this._classesToPreserve = [];
    this._attrsToPreserve = [];
    this._articleTitle = null;
    this._serializer = function (el) {
        if (el && el.nodeType === this.ELEMENT_NODE && el.innerHTML) {
            return el.innerHTML.replace(/^\s*|\s*$/gm, '');
        }
        return "";
    };
    this._logNode = function (content) {
        console.log("_logNode content === " + this._serializer(content));
    };
}

MoStore.prototype = {

    ELEMENT_NODE: 1,
    SCORE: {
        A: 1,
        B: 2,
        C: 3,
        D: 4,
        E: 5,
    },
    REGEXPS: {
        HTML_COMMENT: /(<!--.*?-->)/g,
        DOC_TYPE: /base|head|link|meta|style|title/,
        BLOCK_TYPE: /address|article|aside|footer|header|h1|h2|h3|h4|h5|h6|main|nav|section/,
        TEXT_TYPE: /blockquote|dd|div|dl|dt|figcaption|figure|hr|li|menu|ol|p|pre|ul/,
        IN_TEXT_TYPE: /a|abbr|b|bdi|bdo|br|cite|code|data|dfn|em|i|kbd|mark|q|rp|rt|ruby|s|samp|small|span|strong|sub|sup|time|u|var|wbr/,
        MEDIA_TYPE: /area|audio|img|map|track|video/,
        EMBED_TYPE: /embed|iframe|object|picture|portal|source/,

    },


    startParse: function () {
        var doc = this._doc.cloneNode(true);
        console.log("MoStore startParse ......" + doc.head)

        this._unwrapHTML(doc);
        this._prepareHTML(doc);
        let title = this._getArticleTitle();
        let headInfo = this._affixHeadInfo(doc.head);
        let articleInfo = this._treeArticle(doc.body);
        let tree = this._overTree(articleInfo);
        let mote = this._htmlToMote(tree);
        let res = {
            title: title,
            html: this._serializer(mote).replace(this.REGEXPS.HTML_COMMENT, ''),
            url: "",
            author: "",
            publishTime: "2020-12-31",
            elements: []
        }
        return JSON.stringify(res);
    },

    /**
     * Get the article title as an H1.
     *
     * @return string
     **/
    _getArticleTitle: function () {
        var doc = this._doc;
        var curTitle = "";
        var origTitle = "";

        try {
            curTitle = origTitle = doc.title.trim();

            // If they had an element with id "title" in their HTML
            if (typeof curTitle !== "string")
                curTitle = origTitle = this._getInnerText(doc.getElementsByTagName("title")[0]);
        } catch (e) {/* ignore exceptions setting the title. */
        }

        var titleHadHierarchicalSeparators = false;

        function wordCount(str) {
            return str.split(/\s+/).length;
        }

        // If there's a separator in the title, first remove the final part
        if ((/ [\|\-\\\/>»] /).test(curTitle)) {
            titleHadHierarchicalSeparators = / [\\\/>»] /.test(curTitle);
            curTitle = origTitle.replace(/(.*)[\|\-\\\/>»] .*/gi, "$1");

            // If the resulting title is too short (3 words or fewer), remove
            // the first part instead:
            if (wordCount(curTitle) < 3)
                curTitle = origTitle.replace(/[^\|\-\\\/>»]*[\|\-\\\/>»](.*)/gi, "$1");
        } else if (curTitle.indexOf(": ") !== -1) {
            // Check if we have an heading containing this exact string, so we
            // could assume it's the full title.
            var headings = this._concatNodeLists(
                doc.getElementsByTagName("h1"),
                doc.getElementsByTagName("h2")
            );
            var trimmedTitle = curTitle.trim();
            var match = this._someNode(headings, function (heading) {
                return heading.textContent.trim() === trimmedTitle;
            });

            // If we don't, let's extract the title out of the original title string.
            if (!match) {
                curTitle = origTitle.substring(origTitle.lastIndexOf(":") + 1);

                // If the title is now too short, try the first colon instead:
                if (wordCount(curTitle) < 3) {
                    curTitle = origTitle.substring(origTitle.indexOf(":") + 1);
                    // But if we have too many words before the colon there's something weird
                    // with the titles and the H tags so let's just use the original title instead
                } else if (wordCount(origTitle.substr(0, origTitle.indexOf(":"))) > 5) {
                    curTitle = origTitle;
                }
            }
        } else if (curTitle.length > 150 || curTitle.length < 15) {
            var hOnes = doc.getElementsByTagName("h1");

            if (hOnes.length === 1)
                curTitle = this._getInnerText(hOnes[0]);
        }

        curTitle = curTitle.trim().replace(this.REGEXPS.normalize, " ");
        // If we now have 4 words or fewer as our title, and either no
        // 'hierarchical' separators (\, /, > or ») were found in the original
        // title or we decreased the number of words by more than 1 word, use
        // the original title.
        var curTitleWordCount = wordCount(curTitle);
        if (curTitleWordCount <= 4 &&
            (!titleHadHierarchicalSeparators ||
                curTitleWordCount != wordCount(origTitle.replace(/[\|\-\\\/>»]+/g, "")) - 1)) {
            curTitle = origTitle;
        }

        return curTitle;
    },

    _unwrapHTML: function (doc) {
        console.log("MoStore _unwrapHTML ......")
        // Remove all style tags in head
        this._removeNodes(this._getAllNodesWithTag(doc, ["style", "link", "base", "svg"]));

        this._removeNodes(this._getAllNodesWithTag(doc, ["script", "noscript"]));

//        if (doc.body) {
//           this._replaceBrs(doc.body);
//        }

        //this._replaceNodeTags(this._getAllNodesWithTag(doc, ["font"]), "SPAN");
    },

    _prepareHTML: function (doc) {
        console.log("MoStore _prepareHTML ......")
    },

    _affixHeadInfo: function (head) {
        console.log("MoStore _affixHeadInfo ......")
    },

    _treeArticle: function (body) {
        console.log("MoStore _treeArticle ......");
        let node = body.cloneNode(true);
        // 第一次遍历特征提取
        let scoreNodeList = [];
        let root = node;
        while (node) {
            var matchString = node.className + " " + node.id;
            if (!this._isProbablyVisible(node)) {
                console.log("Removing hidden node - " + matchString);
                node = this._removeAndGetNext(node);
                continue;
            }
            // Remove DIV, SECTION, and HEADER nodes without any content(e.g. text, image, video, or iframe).
            if ((node.tagName === "DIV" || node.tagName === "SECTION" || node.tagName === "HEADER" ||
                    node.tagName === "H1" || node.tagName === "H2" || node.tagName === "H3" ||
                    node.tagName === "H4" || node.tagName === "H5" || node.tagName === "H6") &&
                this._isElementWithoutContent(node)) {
                console.log("Removing _isElementWithoutContent node - " + matchString);
                node = this._removeAndGetNext(node);
                continue;
            }
            // 打分
            this._makingMoTree(node);

            node = this._getNextNode(node);
        }
        // 决策
        this._judgeMoTree(root);
        let moTreeNode = root.firstElementChild;
        while (moTreeNode) {
            var matchString = moTreeNode.className + " " + moTreeNode.id;
            console.log("MoStore moTreeNode  === " + moTreeNode.mostore.score + " tag:: " + moTreeNode.tagName + " ----- " + matchString);
//            if (moTreeNode.mostore.score < 0) {
//                moTreeNode = this._removeAndGetNext(moTreeNode);
//                continue;
//            }
            moTreeNode = this._getNextNode(moTreeNode);
        }
        return root;
    },

    _overTree: function (articleInfo) {
        let tree = articleInfo;
        this._simplifyNestedElements(tree);
        // 去除标签
        this._clean(tree, "button");
        // Remove classes.
        this._cleanClasses(tree);
        // Remove .
        this._cleanUndefineAttributes(tree);

        return tree;
    },

    _htmlToMote: function (tree) {
        console.log("MoStore _htmlToMote ......")
        // 清除注释
        tree.innerHTML.replace(this.REGEXPS.HTML_COMMENT, '')
        return tree;
    },

    _makingMoTree: function (treeNode) {
        let child = treeNode.children;
        let parent = treeNode.parentNode;
        treeNode.mostore = {
            "type": this._getMoNodeType(treeNode),
            "isLeaf": false,
            "childCount": child.length,
            "textCount": 0,
            "brotherCount": 0,
            "size": [0, 0],
            "classLevel": 0,
            "contentLevel": 0,
            "upNode": this._getMoNodeType(treeNode.previousElementSibling),
            "downNode": this._getMoNodeType(treeNode.nextElementSibling),
            "score": 0
        };
        if (parent && parent.children) {
            treeNode.mostore.brotherCount = parent.children.length - 1;
        }

        if (child.length == 0) {
            treeNode.mostore.isLeaf = true;
            treeNode.mostore.textCount = treeNode.innerHTML ? treeNode.innerHTML.length : 0;
        }

        return treeNode;
    },

    _judgeMoTree: function (node) {
        if (!node.mostore) {
            console.error("MoStore _judgeMoTree node.mostore is null")
            return 0;
        }
        if (node.mostore.isLeaf) {
            let currentNodeScore = 0;
            // 对叶子节点进行打分
            if (node.mostore.textCount > 50) {
                currentNodeScore += 10;
            } else if (this._isRange(node.mostore.textCount, 10, 50)) {
                currentNodeScore += 6;
            } else if (this._isRange(node.mostore.textCount, 5, 10)) {
                currentNodeScore -= 3;
            } else if (this._isRange(node.mostore.textCount, 0, 5)) {
                currentNodeScore -= 5;
            }

            node.mostore.score = currentNodeScore;
            return currentNodeScore;
        } else {
            let allChildScore = 0;
            // 非叶子节点,计算其子节点分数和并取平均
            let child = node.children;
            for (var i = 0; i < child.length; i++) {
                allChildScore += this._judgeMoTree(child[i]);
            }
            let currentNodeScore = Math.round(allChildScore / child.length);
            node.mostore.score = currentNodeScore;
            return currentNodeScore;
        }
    },

    _isRange(num, min, max) {
        return num > min && num <= max;
    },

    _getMoNodeType: function (treeNode) {
        if (treeNode && this.REGEXPS.BLOCK_TYPE.test(treeNode.nodeName)) {
            return this.SCORE.A;
        }
        return 0;
    },

    /**
     * Iterates over a NodeList, calls `filterFn` for each node and removes node
     * if function returned `true`.
     *
     * If function is not passed, removes all the nodes in node list.
     *
     * @param NodeList nodeList The nodes to operate on
     * @param Function filterFn the function to use as a filter
     * @return void
     */
    _removeNodes: function (nodeList, filterFn) {
        // Avoid ever operating on live node lists.
        if (this._docJSDOMParser && nodeList._isLiveNodeList) {
            throw new Error("Do not pass live node lists to _removeNodes");
        }
        for (var i = nodeList.length - 1; i >= 0; i--) {
            var node = nodeList[i];
            var parentNode = node.parentNode;
            if (parentNode) {
                if (!filterFn || filterFn.call(this, node, i, nodeList)) {
                    parentNode.removeChild(node);
                }
            }
        }
    },

    _getAllNodesWithTag: function (node, tagNames) {
        if (node.querySelectorAll) {
            return node.querySelectorAll(tagNames.join(","));
        }
        return [].concat.apply([], tagNames.map(function (tag) {
            var collection = node.getElementsByTagName(tag);
            return Array.isArray(collection) ? collection : Array.from(collection);
        }));
    },

    /**
     * Iterate over a NodeList, which doesn't natively fully implement the Array
     * interface.
     *
     * For convenience, the current object context is applied to the provided
     * iterate function.
     *
     * @param  NodeList nodeList The NodeList.
     * @param  Function fn       The iterate function.
     * @return void
     */
    _forEachNode: function (nodeList, fn) {
        Array.prototype.forEach.call(nodeList, fn, this);
    },

    _simplifyNestedElements: function (articleContent) {
        var node = articleContent;
        while (node) {
            if (node.parentNode && ["DIV", "SECTION"].includes(node.tagName) && !(node.id && node.id.startsWith("mote-store"))) {
                if (this._isElementWithoutContent(node)) {
                    node = this._removeAndGetNext(node);
                    continue;
                } else if (this._hasSingleTagInsideElement(node, "DIV") || this._hasSingleTagInsideElement(node, "SECTION")) {
                    var child = node.children[0];
                    for (var i = 0; i < node.attributes.length; i++) {
                        child.setAttribute(node.attributes[i].name, node.attributes[i].value);
                    }
                    node.parentNode.replaceChild(child, node);
                    node = child;
                    continue;
                }
            }

            node = this._getNextNode(node);
        }
    },

    /**
     * Check if this node has only whitespace and a single element with given tag
     * Returns false if the DIV node contains non-empty text nodes
     * or if it contains no element with given tag or more than 1 element.
     *
     * @param Element
     * @param string tag of child element
     **/
    _hasSingleTagInsideElement: function (element, tag) {
        // There should be exactly 1 element child with given tag
        if (element.children.length != 1 || element.children[0].tagName !== tag) {
            return false;
        }

        // And there should be no text nodes with real content
        return !this._someNode(element.childNodes, function (node) {
            return node.nodeType === this.TEXT_NODE &&
                this.REGEXPS.hasContent.test(node.textContent);
        });
    },

    /**
     * Removes the class="" attribute from every element in the given
     * subtree, except those that match CLASSES_TO_PRESERVE and
     * the classesToPreserve array from the options object.
     *
     * @param Element
     * @return void
     */
    _cleanClasses: function (node) {
        var classesToPreserve = this._classesToPreserve;
        var className = (node.getAttribute("class") || "")
            .split(/\s+/)
            .filter(function (cls) {
                return classesToPreserve.indexOf(cls) != -1;
            }).join(" ");

        if (className) {
            node.setAttribute("class", className);
        } else {
            node.removeAttribute("class");
        }

        for (node = node.firstElementChild; node; node = node.nextElementSibling) {
            this._cleanClasses(node);
        }
    },

    /**
     * Removes the class="" attribute from every element in the given
     * subtree, except those that match CLASSES_TO_PRESERVE and
     * the classesToPreserve array from the options object.
     *
     * @param Element
     * @return void
     */
    _cleanUndefineAttributes: function (node) {
        var attributes = node.attributes;
        var attrsToPreserve = this._attrsToPreserve;
        for (var i = 0; i < attributes.length; i++) {
            var attr = attributes[i];
            if (attrsToPreserve.indexOf(attr.name) === -1 || !attr.value) {
                console.log("mono", "attr.value == " + attr.value ,  "attr.name == " + attr.name)
                node.removeAttribute(attr.name);
            }
        }

        for (node = node.firstElementChild; node; node = node.nextElementSibling) {
            this._cleanUndefineAttributes(node);
        }
    },

    _removeAndGetNext: function (node) {
        var nextNode = this._getNextNode(node, true);
        node.parentNode.removeChild(node);
        return nextNode;
    },

    /**
     * Traverse the DOM from node to node, starting at the node passed in.
     * Pass true for the second parameter to indicate this node itself
     * (and its kids) are going away, and we want the next node over.
     *
     * Calling this in a loop will traverse the DOM depth-first.
     */
    _getNextNode: function (node, ignoreSelfAndKids) {
        // First check for kids if those aren't being ignored
        if (!ignoreSelfAndKids && node.firstElementChild) {
            return node.firstElementChild;
        }
        // Then for siblings...
        if (node.nextElementSibling) {
            return node.nextElementSibling;
        }
        // And finally, move up the parent chain *and* find a sibling
        // (because this is depth-first traversal, we will have already
        // seen the parent nodes themselves).
        do {
            node = node.parentNode;
        } while (node && !node.nextElementSibling);

        return node && node.nextElementSibling;
    },

    _isElementWithoutContent: function (node) {
        return node.nodeType === this.ELEMENT_NODE &&
            node.textContent.trim().length == 0 &&
            (node.children.length == 0 ||
                node.children.length == node.getElementsByTagName("br").length + node.getElementsByTagName("hr").length);
    },

    /**
     * Iterate over a NodeList, return true if any of the provided iterate
     * function calls returns true, false otherwise.
     *
     * For convenience, the current object context is applied to the
     * provided iterate function.
     *
     * @param  NodeList nodeList The NodeList.
     * @param  Function fn       The iterate function.
     * @return Boolean
     */
    _someNode: function (nodeList, fn) {
        return Array.prototype.some.call(nodeList, fn, this);
    },
    _isProbablyVisible: function (node) {
        // Have to null-check node.style and node.className.indexOf to deal with SVG and MathML nodes.
        return (!node.style || node.style.display != "none")
            && !node.hasAttribute("hidden")
            //check for "fallback-image" so that wikimedia math images are displayed
            && (!node.hasAttribute("aria-hidden") || node.getAttribute("aria-hidden") != "true"
                || (node.className && node.className.indexOf && node.className.indexOf("fallback-image") !== -1));
    },

    /**
     * Clean a node of all elements of type "tag".
     * @param Element
     * @param string tag to clean
     * @return void
     **/
    _clean: function (e, tag) {
        this._removeNodes(this._getAllNodesWithTag(e, [tag]), function (element) {
            return true;
        });
    },

}

if (typeof module === "object") {
    module.exports = MoStore;
}
