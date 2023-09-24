package com.moyang.mote.edit;

import static android.content.pm.PackageManager.PERMISSION_GRANTED;
import static com.moyang.commons.constant.Constants.ActivityResult.CODE_SELECT_PICTURE;
import static com.moyang.commons.constant.Constants.ActivityResult.CODE_TAKE_PHOTO;
import static com.moyang.commons.constant.Constants.IntentKey.EDIT_STATUS;
import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_NAME;
import static com.moyang.commons.constant.Constants.IntentKey.FOLDER_UUID;
import static com.moyang.commons.constant.Constants.IntentKey.NEW_NOTE;
import static com.moyang.commons.constant.Constants.IntentKey.NOTE_UUID;
import static com.moyang.commons.constant.Constants.NoteEditStatus.EDIT;
import static com.moyang.commons.constant.Constants.NoteEditStatus.SHOW_DETAIL;
import static com.moyang.mote.permission.PermissionHelper.REQUEST_CODE_CAMERA;
import static com.moyang.mote.permission.PermissionHelper.REQUEST_CODE_PHOTO;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;

import com.moyang.mote.R;
import com.moyang.mote.base.BaseActivity;
import com.moyang.mote.edit.image.ImageHelper;

/**
 * @author moyang
 */
public class MoteEditActivity extends BaseActivity {

    private static final String TAG = "MoteEditActivity";

    private MoteEditFragment mEditFragment;

    public static void start(Context context, String uuid) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteEditActivity.class);
        intent.putExtra(NOTE_UUID, uuid);
        intent.putExtra(EDIT_STATUS, SHOW_DETAIL);
        context.startActivity(intent);
    }

    public static void start(Context context, String folderUuid, String folderName) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteEditActivity.class);
        intent.putExtra(EDIT_STATUS, EDIT);
        intent.putExtra(NEW_NOTE, true);
        intent.putExtra(FOLDER_UUID, folderUuid);
        intent.putExtra(FOLDER_NAME, folderName);
        context.startActivity(intent);
    }

    public static void start(Context context, String uuid, String folderUuid, String folderName) {
        if (context == null) {
            Log.d(TAG, "start: context is null");
            return;
        }
        Intent intent = new Intent(context, MoteEditActivity.class);
        intent.putExtra(NOTE_UUID, uuid);
        intent.putExtra(EDIT_STATUS, SHOW_DETAIL);
        intent.putExtra(FOLDER_UUID, folderUuid);
        intent.putExtra(FOLDER_NAME, folderName);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mote_edit);
        initFragment();
    }

    private void initFragment() {
        if (mEditFragment == null) {
            mEditFragment = MoteEditFragment.newInstance();
        }
        final Intent intent = getIntent();
        mEditFragment.setArguments(intent.getExtras());
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.edit_fragment_container, mEditFragment);
        transaction.commit();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case REQUEST_CODE_CAMERA:
                Log.i(TAG, "requestCode == REQUEST_CODE_CAMERA");
                if (grantResults[0] == PERMISSION_GRANTED) {
                    ImageHelper.takePhoto();
                }
                break;
            case REQUEST_CODE_PHOTO:
                Log.i(TAG, "requestCode == REQUEST_CODE_PHOTO");
                if (grantResults[0] == PERMISSION_GRANTED) {
                    ImageHelper.selectPicture();
                }
                break;
            default:
                break;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.i(TAG, "onActivityResult resultCode == " + requestCode + " resultCode == " + resultCode);
        if (resultCode != RESULT_OK) {
            Toast.makeText(MoteEditActivity.this, "返回结果无效,请重试!", Toast.LENGTH_SHORT).show();
            return;
        }
        switch (requestCode) {
            case CODE_TAKE_PHOTO:
                if (mEditFragment != null) {
                    mEditFragment.onTakePhotoSuccess();
                }
                break;
            case CODE_SELECT_PICTURE:
                if (data != null && mEditFragment != null) {
                    mEditFragment.onSelectPictureSuccess(data);
                }
                break;
            default:
                break;
        }
    }
}