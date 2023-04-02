package com.moyang.mote.edit;

/**
 * @Description:
 * @author: moyang
 * @date: 2022/11/13 20:39
 */
public interface OnEditorMenuClick {

    /**
     * 点击清单按钮
     */
    void clickCheckList();

    /**
     * 点击字体按钮
     */
    void clickFont();

    /**
     * 点击段落按钮
     */
    void clickParagraph();

    /**
     * 点击图片按钮
     */
    void clickAddImage();

    /**
     * 点击更多按钮
     */
    void clickMore();

    /**
     * 点击完成按钮
     */
    void clickDone();

    /**
     * 点击返回按钮
     */
    void clickBack();

    /**
     * 点击撤销按钮
     */
    void clickUndo();

    /**
     * 点击恢复按钮
     */
    void clickRedo();

    /**
     * 分享
     */
    void clickShare();
}
