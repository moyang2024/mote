package com.moyang.mote.send;

import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_COPY;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_LINK;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_PRINT;
import static com.moyang.mote.commons.CommonConstants.ShareOption.OPTION_SAVE_FILE;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_DOC;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_HTML;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_PDF;
import static com.moyang.mote.commons.CommonConstants.ShareType.TYPE_TXT;
import static com.moyang.mote.utils.MoUtils.MOTE_AUTHORITY;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.R;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.db.modao.bean.NoteBean;
import com.moyang.mote.send.app.MoAppInfo;
import com.moyang.mote.utils.MoUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/16 23:54
 */
public class MoShareManager {

    private static final String SEND_TYPE_TXT = "text/plain";

    private static final String SEND_TYPE_HTML = "text/html";

    private static final String SEND_TYPE_DOC = "application/msword";

    private static final String SEND_TYPE_PDF = "application/pdf";

    private static final String SEND_TYPE_ANY = "*/*";

    public static String getMimeType(int shareType) {
        switch (shareType) {
            case TYPE_TXT:
                return SEND_TYPE_TXT;
            case TYPE_HTML:
                return SEND_TYPE_HTML;
            case TYPE_DOC:
                return SEND_TYPE_DOC;
            case TYPE_PDF:
                return SEND_TYPE_PDF;
            default:
                return SEND_TYPE_ANY;
        }
    }

    public static List<MoAppInfo> getShareApps(Context context, String sendIntentType) {
        List<MoAppInfo> mApps = new ArrayList<>();
        Intent sharingIntent = new Intent(Intent.ACTION_SEND, null);
        sharingIntent.setType(TextUtils.isEmpty(sendIntentType) ? SEND_TYPE_ANY : sendIntentType);
        PackageManager packageManager = context.getPackageManager();
        final List<ResolveInfo> resolveInfoList = packageManager.queryIntentActivities(sharingIntent, 0);
        for (ResolveInfo app : resolveInfoList) {
            final ApplicationInfo applicationInfo = app.activityInfo.applicationInfo;
            final Drawable appIcon = applicationInfo.loadIcon(packageManager);
            final String packageName = applicationInfo.packageName;
            final String label = applicationInfo.loadLabel(packageManager).toString();
            MoAppInfo moAppInfo = new MoAppInfo(appIcon, packageName, label);
            mApps.add(moAppInfo);
        }
        return mApps.stream().distinct().collect(Collectors.toList());
    }

    public static void shareByApp(int shareType, MoAppInfo appInfo, NoteBean noteData) {
        if (appInfo == null || noteData == null) {
            return;
        }
        String sendIntentType = getMimeType(shareType);
        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.setPackage(appInfo.getPackageName());
        // 比如发送文本形式的数据内容
        String shareContent = buildShareText(shareType, noteData);
        String uri = buildShareUri(shareType, noteData);
        sendIntent.putExtra(Intent.EXTRA_TEXT, shareContent);
        sendIntent.putExtra(Intent.EXTRA_STREAM, uri);
        sendIntent.setType(sendIntentType);
        // 授予目录临时共享权限
        sendIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION
                | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
        final Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        currentActivity.startActivity(sendIntent);
    }

    private static String buildShareUri(int shareType, NoteBean noteData) {
        if (isTextType(shareType)) {
            return null;
        }
        final Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        File file = new File("");
        Uri uri = FileProvider.getUriForFile(currentActivity, MOTE_AUTHORITY, file);
        return uri.toString();
    }

    private static boolean isTextType(int shareType) {
        return getMimeType(shareType).startsWith("text/");
    }

    private static String buildShareText(int shareType, NoteBean noteData) {
        if (noteData == null) {
            return "";
        }
        switch (shareType) {
            case TYPE_HTML:
                return noteData.htmlContent;
            default:
                return noteData.plainText;
        }
    }

    public static void shareOnOption(int shareType, int option, NoteBean noteData) {
        if (noteData == null) {
            return;
        }
        switch (option) {
            case OPTION_COPY:
                final String text = MoteApplication.getContext().getString(R.string.copy_success);
                final boolean showToast = MoUtils.showToast(text);
                if (showToast) {
                    copyNote(noteData);
                } else {
                    final Context context = MoteApplication.getContext();
                    Toast.makeText(context, R.string.option_fail, Toast.LENGTH_SHORT).show();
                }
                break;
            case OPTION_LINK:
                break;
            case OPTION_PRINT:
                break;
            case OPTION_SAVE_FILE:
                break;
            default:
                break;
        }
    }

    private static void copyNote(NoteBean noteData) {
        final Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        ClipboardManager clipboard = (ClipboardManager)
                currentActivity.getSystemService(Context.CLIPBOARD_SERVICE);
        // Creates a new text clip to put on the clipboard
        ClipData clip = ClipData.newHtmlText(MoUtils.getAppLabel(), noteData.plainText, noteData.htmlContent);
        // Set the clipboard's primary clip.
        clipboard.setPrimaryClip(clip);
    }
}
