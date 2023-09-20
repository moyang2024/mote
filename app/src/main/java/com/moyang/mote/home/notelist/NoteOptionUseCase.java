package com.moyang.mote.home.notelist;

import android.content.Context;

import androidx.annotation.NonNull;

import com.moyang.mote.R;
import com.moyang.mote.db.modao.bean.NoteListItem;
import com.moyang.mote.send.MoBottomSheetDialog;
import com.moyang.mote.ui.DeleteDialog;
import com.moyang.mote.ui.DialogClickListener;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/8 23:56
 */
public class NoteOptionUseCase {

    public static void showDeleteDialog(Context context, DialogClickListener dialogClickListener, int size) {
        DeleteDialog dialog = new DeleteDialog(context, R.style.Dialog_style);
        dialog.setClickListener(dialogClickListener, size);
        dialog.show();
    }

    public static void showShareDialog(Context context,@NonNull NoteListItem item, DialogClickListener dialogClickListener) {
        MoBottomSheetDialog dialog = new MoBottomSheetDialog(context, R.style.BottomSheetDialog);
        dialog.setClickListener(dialogClickListener, item);
        dialog.show();
    }
}
