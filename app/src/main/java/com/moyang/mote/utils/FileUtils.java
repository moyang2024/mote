package com.moyang.mote.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * @Description: 文件处理工具类
 * @author: moyang
 * @date: 2023/2/11 22:21
 */
public class FileUtils {

    private static final  String TAG = "FileUtils";

    public static File createFile(File parent, String fileName) {
        return createFileByReplace(parent,fileName);
    }

    private static File createFileByReplace(File parent, String fileName) {
        File file = new File(parent, fileName);
        deleteFile(file);
        try {
            boolean res = file.createNewFile();
            Log.i(TAG, "createNewFile result is " + res + " fileName == " + fileName);
        } catch (IOException e) {
            Log.e(TAG, "createNewFile error IOException == " + e.getMessage() + " fileName == " + fileName);
        }
        return file;
    }

    public static File createDirIfNotExist(File parent, String dirName) {
        if (parent == null) {
            return null;
        }
        File file = new File(parent, dirName);
        if (!file.exists() || !file.isDirectory()) {
            boolean res = file.mkdir();
            Log.i(TAG, "createDirIfNotExist result is " + res + " dirName == " + dirName);
        }
        return file;
    }

    /**
     * 文件的复制操作方法
     * @param fromFile 准备复制的文件
     * @param toFile 要复制的文件的目录
     */
    public static void copyFile(File fromFile, File toFile){
        if(!fromFile.exists()){
            return;
        }
        if(!fromFile.isFile()){
            return;
        }
        if(!fromFile.canRead()){
            return;
        }
        deleteFile(toFile);
        try {
            FileInputStream  inputStream = new FileInputStream(fromFile);
            FileOutputStream outputStream = new FileOutputStream(toFile);
            byte[] bt = new byte[1024];
            int flag;
            while((flag=inputStream.read(bt)) > 0){
                outputStream.write(bt,0, flag);
            }
            //关闭输入、输出流
            inputStream.close();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 文件的移动操作方法
     * @param fromFile 准备移动的文件
     * @param toFile 要移动的文件的目录
     */
    public static void moveFile(File fromFile, File toFile){
        copyFile(fromFile, toFile);
        deleteFile(fromFile);
    }

    public static void deleteFile(File file) {
        if (file == null) {
            return;
        }
        if (file.exists()) {
            boolean res = file.delete();
            Log.i(TAG, "delete file result is " + res + " fileName == " + file.getName());
        }
    }

    /**
     * 判断文件是否存在
     *
     * @param filePath 文件路径
     * @return {@code true}: 存在<br>{@code false}: 不存在
     */
    public static boolean isFileExists(final String filePath) {
        return isFileExists(getFileByPath(filePath));
    }

    /**
     * 判断文件是否存在
     *
     * @param file 文件
     * @return {@code true}: 存在<br>{@code false}: 不存在
     */
    public static boolean isFileExists(final File file) {
        return file != null && file.exists();
    }

    /**
     * 判断是否是目录
     *
     * @param file 文件
     * @return {@code true}: 是<br>{@code false}: 否
     */
    public static boolean isDir(final File file) {
        return isFileExists(file) && file.isDirectory();
    }

    /**
     * 判断是否是文件
     *
     * @param filePath 文件路径
     * @return {@code true}: 是<br>{@code false}: 否
     */
    public static boolean isFile(final String filePath) {
        return isFile(getFileByPath(filePath));
    }

    /**
     * 判断是否是文件
     *
     * @param file 文件
     * @return {@code true}: 是<br>{@code false}: 否
     */
    public static boolean isFile(final File file) {
        return isFileExists(file) && file.isFile();
    }

    /**
     * 根据文件路径获取文件
     *
     * @param filePath 文件路径
     * @return 文件
     */
    public static File getFileByPath(final String filePath) {
        return TextUtils.isEmpty(filePath) ? null : new File(filePath);
    }

    /**
     * 获取Uri文件路径
     * @param context 上下文
     * @param uri 文件uri
     * @return 文件路径
     */
    public static String getRealPathFromUri(Context context, Uri uri) {
        String filePath = "";
        String scheme = uri.getScheme();
        if (scheme == null) {
            filePath = uri.getPath();
        } else if (ContentResolver.SCHEME_FILE.equals(scheme)) {
            filePath = uri.getPath();
        } else if (ContentResolver.SCHEME_CONTENT.equals(scheme)) {
            String[] proj = { MediaStore.Images.Media.DATA };
            Cursor cursor = context.getContentResolver().query(uri, proj, null, null, null);
            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    int columnIndex = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
                    filePath = cursor.getString(columnIndex);
                }
                cursor.close();
            }
            if (TextUtils.isEmpty(filePath)) {
                filePath = getFilePathForNonMediaUri(context, uri);
            }
        }
        return filePath;
    }

    //非媒体文件中查找
    private static String getFilePathForNonMediaUri(Context context, Uri uri) {
        String filePath = "";
        Cursor cursor = context.getContentResolver().query(uri, null, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int columnIndex = cursor.getColumnIndexOrThrow("_data");
                filePath = cursor.getString(columnIndex);
            }
            cursor.close();
        }
        return filePath;
    }

    /**
     * Gets the content:// URI from the given corresponding path to a file
     *
     * @param context 上下文
     * @param file 文件
     * @return content Uri
     */
    public static Uri getMediaContentUri(Context context, File file) {
        String filePath = file.getAbsolutePath();
        Cursor cursor = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
                new String[] { MediaStore.Video.Media._ID }, MediaStore.Video.Media.DATA + "=? ",
                new String[] { filePath }, null);
        if (cursor != null && cursor.moveToFirst()) {
            final int columnIndex = cursor.getColumnIndex(MediaStore.MediaColumns._ID);
            int id = cursor.getInt(columnIndex);
//            content://media/external/audio/media
//            content://media/external/images/media
            Uri baseUri = Uri.parse("content://media/external/video/media");
            return Uri.withAppendedPath(baseUri, "" + id);
        } else {
            if (file.exists()) {
                ContentValues values = new ContentValues();
                values.put(MediaStore.Video.Media.DATA, filePath);
                return context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values);
            } else {
                return null;
            }
        }
    }
}
