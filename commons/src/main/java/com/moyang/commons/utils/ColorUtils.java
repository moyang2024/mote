package com.moyang.commons.utils;

import java.util.Locale;

/**
 * @Description: 颜色工具类
 * @author: moyang
 * @date: 2022/12/3 17:27
 */
public class ColorUtils {

    /**
     * 获取android颜色的十六进制字符值
     * @param contextColor 需要转化的整型颜色值
     * @return 十六进制字符值
     */
    public static String toHexEncoding(int contextColor) {
        StringBuilder stringBuilder = new StringBuilder();
        String colorEnd = String.format(Locale.ROOT, "%08x", contextColor);
        if (colorEnd.length() > 2) {
            colorEnd = colorEnd.substring(2);
        }
        stringBuilder.append("#");
        stringBuilder.append(colorEnd);
        return stringBuilder.toString();
    }
}
