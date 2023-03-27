package com.moyang.mote.utils;

import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/**
 * @Description: 动画工具类
 * @author: moyang
 * @date: 2023/3/27 22:28
 */
public class AnimationUtils {

    /**
     * 获取向上平移显示动画
     * @return 平移动画
     */
    public static TranslateAnimation getUpShowTranslateAnimation() {
        //向上位移显示动画  从自身位置的最下端向上滑动了自身的高度
        TranslateAnimation translateAniShow = new TranslateAnimation(
                //RELATIVE_TO_SELF表示操作自身
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示开始的X轴位置
                0,
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示结束的X轴位置
                0,
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示开始的Y轴位置
                1,
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示结束的Y轴位置
                0);
        translateAniShow.setRepeatMode(Animation.REVERSE);
        translateAniShow.setDuration(1000);
        return translateAniShow;
    }

    /**
     * 获取向下平移隐藏动画
     * @return 平移动画
     */
    public static TranslateAnimation getDownHideTranslateAnimation() {
        //向下位移隐藏动画  从自身位置的最上端向下滑动了自身的高度
        TranslateAnimation translateAniHide = new TranslateAnimation(
                //RELATIVE_TO_SELF表示操作自身
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示开始的X轴位置
                0,
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示结束的X轴位置
                0,
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示开始的Y轴位置
                0,
                Animation.RELATIVE_TO_SELF,
                //fromXValue表示结束的Y轴位置
                1);
        translateAniHide.setRepeatMode(Animation.REVERSE);
        translateAniHide.setDuration(1000);
        return translateAniHide;
    }

}
