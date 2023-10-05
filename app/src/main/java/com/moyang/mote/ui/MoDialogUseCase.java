package com.moyang.mote.ui;

import android.content.Context;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;

import com.moyang.mote.R;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.home.folder.CreateFolderDialog;
import com.moyang.mote.send.MoBottomSheetDialog;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/8 23:56
 */
public class MoDialogUseCase {

    public static void showConfirmDialog(Context context, DialogDataListener dialogDataListener) {
        ConfirmDialog dialog = new ConfirmDialog(context, R.style.Dialog_style);
        dialog.setDataListener(dialogDataListener);
        dialog.show();
    }

    public static void showShareDialog(Context context,@NonNull NoteListItem item, DialogDataListener dialogDataListener) {
        MoBottomSheetDialog dialog = new MoBottomSheetDialog(context, R.style.BottomSheetDialog);
        dialog.setClickListener(dialogDataListener, item);
        dialog.show();
    }

    public static void showCreateFolderDialog(Context context, DialogDataListener dialogDataListener, String defaultName) {
        CreateFolderDialog dialog = new CreateFolderDialog(context, R.style.BottomSheetDialog);
        dialog.setClickListener(dialogDataListener, defaultName);
        dialog.show();
    }

    public static void showRenameFolderDialog(Context context, DialogDataListener dialogDataListener, String defaultName) {
        RenameDialog dialog = new RenameDialog(context, R.style.BottomSheetDialog);
        dialog.setClickListener(dialogDataListener, defaultName);
        dialog.show();
    }

    public static void settingDialogWindow(Window window) {
        if (window != null) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            //设置dialog在界面中的属性
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
            //背景全透明
            window.setDimAmount(0f);
        }
    }
}
