package com.moyang.mote.ui;

/**
 * @Description: 对话窗点击事件
 * @author: moyang
 * @date: 2023/9/21 0:11
 */
public interface DialogDataListener {

    /**
     * 获取dialog标题
     * @return 标题
     */
    default String getDialogTitle(){return null;}

    /**
     * OK
     */
    default void onOk() {}

    /**
     * cancel
     */
    default void onCancel() {}

    /**
     * OK
     * @param result 结果
     */
    default void onOk(String result) {}

    /**
     * 检查是否有重复名字
     * @param newName newName
     * @return 是否重复
     */
    default boolean checkDuplicate(String newName) { return false;}
}
