package com.moyang.mote.edit;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageButton;

import androidx.lifecycle.ViewModelProvider;

import com.moyang.commons.constant.Constants;
import com.moyang.mote.R;
import com.moyang.mote.base.BaseFragment;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.databinding.FragmentMoteEditBinding;
import com.moyang.mote.edit.webview.WebViewBright;

/**
 * @author moyang
 */
public class MoteEditFragment extends BaseFragment<FragmentMoteEditBinding,MoteEditViewModel> implements View.OnClickListener {

    private WebViewBright mWebViewBright;

    public static MoteEditFragment newInstance() {
        return new MoteEditFragment();
    }

    @Override
    protected int getLayoutResId() {
        return R.layout.fragment_mote_edit;
    }

    @Override
    protected void initViewModel() {
        mViewModel = new ViewModelProvider(this).get(MoteEditViewModel.class);
    }

    @Override
    protected void bindViewModel() {
        mDataBinding.setViewModel(mViewModel);
    }

    @Override
    protected void init() {
        initWebBridge();
        initToolBar();
        initListener();
    }

    private void initWebBridge() {
        mDataBinding.moWebView.setPageListener(() -> {
            mWebViewBright.renderMote(false, "1111");
        });
        mWebViewBright = new WebViewBright(mDataBinding.moWebView);
    }

    private void initListener() {
        ImageButton todoImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_todo_btn);
        todoImgBtn.setOnClickListener(this);
        ImageButton fontImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_font_btn);
        fontImgBtn.setOnClickListener(this);
        ImageButton ImageImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_image_btn);
        ImageImgBtn.setOnClickListener(this);
        ImageButton paragraphImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_paragraph_btn);
        paragraphImgBtn.setOnClickListener(this);
        ImageButton moreImgBtn = mDataBinding.moEditorMenu.findViewById(R.id.editor_more_btn);
        moreImgBtn.setOnClickListener(this);
    }

    private void initToolBar() {
        mDataBinding.moToolbar.setNavigationIcon(R.drawable.ic_baseline_arrow_back_24);
        mDataBinding.moToolbar.setNavigationOnClickListener(v -> {
            MoActivityManager.getInstance().getCurrentActivity().finish();
        });
        mDataBinding.moToolbar.inflateMenu(R.menu.toolbar_menu);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.editor_font_btn:
                mDataBinding.moWebView.requestFocus();
                mWebViewBright.textBold();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.FONT);
                break;
            case R.id.editor_paragraph_btn:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.PARAGRAPH);
                break;
            case R.id.editor_image_btn:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.IMAGE);
                break;
            case R.id.editor_more_btn:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.MORE);
                break;
            default:
                mDataBinding.moWebView.requestFocus();
                mDataBinding.moEditorPanel.openOrClose(Constants.NoteEditMenuIndex.DEFAULT);
                break;

        }
    }
}