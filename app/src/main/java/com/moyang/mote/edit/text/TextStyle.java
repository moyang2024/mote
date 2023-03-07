package com.moyang.mote.edit.text;

/**
 * @Description: 文本样式
 * @author: moyang
 * @date: 2022/11/16 22:16
 */
public class TextStyle {

    private boolean bold;

    private boolean italic;

    private boolean underline;

    private boolean strikethrough;

    private boolean code;

    private boolean subscript;

    private boolean superscript;

    private boolean rtl;

    private boolean link;

    private String selectedElementKey;

    private String blockType;

    private String fontColor;

    private String bgColor;

    private String fontSize;

    private String codeLanguage;

    private String fontFamily;

    private int indent;

    private String align;

    private String highlight;

    public boolean isBold() {
        return bold;
    }

    public boolean isItalic() {
        return italic;
    }

    public boolean isUnderline() {
        return underline;
    }

    public boolean isStrikethrough() {
        return strikethrough;
    }

    public boolean isCode() {
        return code;
    }

    public boolean isSubscript() {
        return subscript;
    }

    public boolean isSuperscript() {
        return superscript;
    }

    public boolean isRtl() {
        return rtl;
    }

    public boolean isLink() {
        return link;
    }

    public String getSelectedElementKey() {
        return selectedElementKey;
    }

    public String getBlockType() {
        return blockType;
    }

    public String getFontColor() {
        return fontColor;
    }

    public String getBgColor() {
        return bgColor;
    }

    public String getFontSize() {
        return fontSize;
    }

    public String getCodeLanguage() {
        return codeLanguage;
    }

    public String getFontFamily() {
        return fontFamily;
    }

    public int getIndent() {
        return indent;
    }

    public String getAlign() {
        return align;
    }

    public String getHighlight() {
        return highlight;
    }
}
