package com.moyang.mote.edit.text;

/**
 * @Description: 文本样式
 * @author: moyang
 * @date: 2022/11/16 22:16
 */
public class TextStyle {

    private boolean todo;

    private boolean bold;

    private boolean italic;

    private boolean underline;

    private boolean strikethrough;

    private String fontColor;

    private String backgroundColor;

    private int fontSize;

    private int intent;

    private String align;

    private String paragraph;

    private String list;


    public boolean isBold() {
        return bold;
    }

    public void setBold(boolean bold) {
        this.bold = bold;
    }
}
