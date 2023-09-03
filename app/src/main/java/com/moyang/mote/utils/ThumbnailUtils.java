package com.moyang.mote.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;

import com.moyang.mote.MoteApplication;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

/**
 * @Description: 缩略图生成工具类
 * @author: moyang
 * @date: 2023/3/12 17:07
 */
public class ThumbnailUtils {

    private static final String THUMBNAIL_IMAGE_NAME = "thumbnail.jpg";

    /**
     * 质量压缩
     * @param bmp 原图bitmap
     * @param file 压缩后保存的文件
     */
    public static void compressImageToFile(Bitmap bmp, File file) {
        // 0-100 100为不压缩
        int options = 100;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        // 把压缩后的数据存放到outputStream中
        bmp.compress(Bitmap.CompressFormat.JPEG, options, outputStream);
        try {
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(outputStream.toByteArray());
            fos.flush();
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 尺寸压缩
     * @param bmp 原图bitmap
     * @param file 压缩后保存的文件
     */
    public static void compressBitmapToFile(Bitmap bmp, File file){
        // 尺寸压缩倍数,值越大，图片尺寸越小
        int ratio = 10;
        // 压缩Bitmap到对应尺寸
        Bitmap result = Bitmap.createBitmap(bmp.getWidth() / ratio, bmp.getHeight() / ratio, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(result);
        Rect rect = new Rect(0, 0, bmp.getWidth() / ratio, bmp.getHeight() / ratio);
        canvas.drawBitmap(bmp, null, rect, null);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        // 把压缩后的数据存放到outputStream中
        result.compress(Bitmap.CompressFormat.JPEG, 100 ,outputStream);
        try {
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(outputStream.toByteArray());
            fos.flush();
            fos.close();
        } catch (Exception e) {
            Log.e("mono", e.getMessage());
        }
    }

    /**
     * 设置图片的采样率，降低图片像素
     * @param filePath 原图文件路径
     * @param file 压缩后的文件
     */
    public static void compressBitmap(String filePath, File file){
        // 数值越高，图片像素越低
        int inSampleSize = 2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        //采样率
        options.inSampleSize = inSampleSize;
        Bitmap bitmap = BitmapFactory.decodeFile(filePath, options);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        // 把压缩后的数据存放到outputStream中
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100 ,outputStream);
        try {
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(outputStream.toByteArray());
            fos.flush();
            fos.close();
        } catch (Exception e) {
            Log.e("mono", e.getMessage());
        }
    }

    public static void saveNoteThumbnailImage(String noteUuid, String firstImageName) {
        Context context = MoteApplication.getContext();
        if (context == null) {
            return;
        }
        File firstImage = MoUtils.getNoteFile(context, noteUuid, firstImageName);
        String firstImagePath = firstImage.getPath();
        File thumbnailImage = MoUtils.getNoteFile(context, noteUuid, THUMBNAIL_IMAGE_NAME);
        compressBitmap(firstImagePath, thumbnailImage);
    }

    public static File getNoteThumbnailFile(String uuid) {
        return MoUtils.getNoteFile(MoteApplication.getContext(), uuid, THUMBNAIL_IMAGE_NAME);
    }
}
