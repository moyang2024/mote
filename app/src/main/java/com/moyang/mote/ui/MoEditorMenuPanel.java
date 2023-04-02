package com.moyang.mote.ui;

import static android.content.pm.PackageManager.PERMISSION_GRANTED;
import static com.moyang.commons.constant.TextStyleConstants.ALIGN_CENTER;
import static com.moyang.commons.constant.TextStyleConstants.ALIGN_JUSTIFY;
import static com.moyang.commons.constant.TextStyleConstants.ALIGN_LEFT;
import static com.moyang.commons.constant.TextStyleConstants.ALIGN_RIGHT;
import static com.moyang.commons.constant.TextStyleConstants.H1;
import static com.moyang.commons.constant.TextStyleConstants.H2;
import static com.moyang.commons.constant.TextStyleConstants.H3;
import static com.moyang.commons.constant.TextStyleConstants.H4;
import static com.moyang.commons.constant.TextStyleConstants.LIST_DISORDER;
import static com.moyang.commons.constant.TextStyleConstants.LIST_ORDER;
import static com.moyang.commons.constant.TextStyleConstants.MAX_INDENT;
import static com.moyang.commons.constant.TextStyleConstants.MAX_LIST_INDENT;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_BLACK;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_BLUE;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_DEFAULT_COLOR;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_GREEN;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_ORANGE;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_PARAGRAPH;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_RED;
import static com.moyang.commons.constant.TextStyleConstants.TEXT_YELLOW;
import static com.moyang.mote.permission.PermissionHelper.REQUEST_CODE_CAMERA;
import static com.moyang.mote.permission.PermissionHelper.REQUEST_CODE_PHOTO;
import static com.moyang.mote.utils.MoUtils.SOFT_INPUT_TIME;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.LifecycleOwner;

import com.moyang.commons.async.ThreadManager;
import com.moyang.commons.constant.Constants;
import com.moyang.commons.utils.ColorUtils;
import com.moyang.mote.R;
import com.moyang.mote.commons.manager.MoActivityManager;
import com.moyang.mote.databinding.EditorPanelFontBinding;
import com.moyang.mote.databinding.EditorPanelImageBinding;
import com.moyang.mote.databinding.EditorPanelParagraphBinding;
import com.moyang.mote.edit.image.ImageHelper;
import com.moyang.mote.edit.image.OnEditImageClick;
import com.moyang.mote.edit.text.OnEditorTextClick;
import com.moyang.mote.edit.text.TextEditorViewModel;
import com.moyang.mote.edit.text.TextStyle;
import com.moyang.mote.edit.webview.IWebViewInterface;
import com.moyang.mote.utils.MoUtils;
import com.moyang.mote.utils.MsonUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Description: menu选项弹出底部面板
 * @author: moyang
 * @date: 2022/8/28 22:59
 */
public class MoEditorMenuPanel extends FrameLayout implements OnEditorTextClick, OnEditImageClick {

    private static final String TAG = "MoEditorMenuPanel";

    private static final int[] COLOR_LIST = {
            R.color.color_red,
            R.color.color_orange,
            R.color.color_yellow,
            R.color.color_green,
            R.color.color_blue,
            R.color.color_black
    };

    private static final int[] BACK_COLOR_LIST = {
            R.color.color_orange
    };

    private final Context mContext;
    private final LayoutInflater layoutInflater;
    private TextEditorViewModel mTextEditorViewModel;

    private int mCurrentOpenIndex;

    private EditorPanelFontBinding mFontDataBinding;
    private EditorPanelParagraphBinding mParagraphDataBinding;
    private EditorPanelImageBinding mImageDataBinding;

    private IWebViewInterface webViewBridge;

    public MoEditorMenuPanel(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
        Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
        layoutInflater = currentActivity.getLayoutInflater();
    }

    public void init(IWebViewInterface webViewInterface, TextEditorViewModel textEditorViewModel, LifecycleOwner viewLifecycleOwner) {
        webViewBridge = webViewInterface;
        mTextEditorViewModel = textEditorViewModel;
        mTextEditorViewModel.getTextStyleLiveData().observe(viewLifecycleOwner, textStyle -> {
            Log.i("moyang99", "getTextStyleLiveData onChanged .... " + MsonUtils.getJson(textStyle));
            switch (mCurrentOpenIndex) {
                case Constants.NoteEditMenuIndex.FONT:
                    updateFontByTextStyle(textStyle);
                    break;
                case Constants.NoteEditMenuIndex.PARAGRAPH:
                    updateParagraphByTextStyle(textStyle);
                    break;
                default:
                    break;
            }
        });
    }

    /**
     * 可替换为xml实现
     * @param textStyle 样式
     */
    private void updateFontByTextStyle(TextStyle textStyle) {
        if (textStyle == null) {
            return;
        }
        Log.i(TAG, "updateFontByTextStyle");
        mFontDataBinding.textBold.setSelected(textStyle.isBold());
        mFontDataBinding.textItalic.setSelected(textStyle.isItalic());
        mFontDataBinding.textUnderline.setSelected(textStyle.isUnderline());
        mFontDataBinding.textStrikethrough.setSelected(textStyle.isStrikethrough());

        mFontDataBinding.highlight.setSelected(!TextUtils.isEmpty(textStyle.getHighlight()));
        mFontDataBinding.textH1.setSelected(TextUtils.equals(textStyle.getBlockType(), H1));
        mFontDataBinding.textH2.setSelected(TextUtils.equals(textStyle.getBlockType(), H2));
        mFontDataBinding.textH3.setSelected(TextUtils.equals(textStyle.getBlockType(), H3));
        mFontDataBinding.textH4.setSelected(TextUtils.equals(textStyle.getBlockType(), H4));
        mFontDataBinding.textNormal.setSelected(TextUtils.equals(textStyle.getBlockType(), TEXT_PARAGRAPH));

        // 颜色
        List<String> colorList = Arrays.stream(COLOR_LIST).mapToObj(item ->
                ColorUtils.toHexEncoding(mContext.getColor(item))).collect(Collectors.toList());
        String textColor = textStyle.getFontColor();
        int index = colorList.indexOf(textColor);
        mFontDataBinding.textColorRed.setSelected(TEXT_RED == index);
        mFontDataBinding.textColorOrange.setSelected(TEXT_ORANGE == index);
        mFontDataBinding.textColorYellow.setSelected(TEXT_YELLOW == index);
        mFontDataBinding.textColorGreen.setSelected(TEXT_GREEN == index);
        mFontDataBinding.textColorBlue.setSelected(TEXT_BLUE == index);
        mFontDataBinding.textColorBlack.setSelected(TEXT_BLACK == index || TEXT_DEFAULT_COLOR == index);
        mFontDataBinding.textColorRed.invalidate();
    }

    private void updateParagraphByTextStyle(TextStyle textStyle) {
        if (textStyle == null) {
            return;
        }
        Log.i(TAG, "updateParagraphByTextStyle");
        String align = textStyle.getAlign();
        mParagraphDataBinding.alignJustify.setSelected(TextUtils.equals(align, ALIGN_JUSTIFY));
        mParagraphDataBinding.alignLeft.setSelected(TextUtils.equals(align, ALIGN_LEFT));
        mParagraphDataBinding.alignCenter.setSelected(TextUtils.equals(align, ALIGN_CENTER));
        mParagraphDataBinding.alignRight.setSelected(TextUtils.equals(align, ALIGN_RIGHT));


        String listType = textStyle.getBlockType();
        boolean isOrderNumberList = TextUtils.equals(listType, LIST_ORDER);
        boolean isDisorderBulletList = TextUtils.equals(listType, LIST_DISORDER);
        mParagraphDataBinding.textListOrder.setSelected(isOrderNumberList);
        mParagraphDataBinding.textListDisorder.setSelected(isDisorderBulletList);

        int indent = textStyle.getIndent();
        int max = mTextEditorViewModel.isList() ? MAX_LIST_INDENT : MAX_INDENT;
        mParagraphDataBinding.textIndentIncrease.setEnabled(indent < max);
        mParagraphDataBinding.textIndentDecrease.setEnabled(indent > 0);
    }

    /**
     * 面板是否打开
     * @return true 打开
     */
    public boolean isOpened() {
        return mCurrentOpenIndex != Constants.NoteEditMenuIndex.DEFAULT;
    }

    /**
     * 打开或关闭面板
     */
    public void openOrClose(int index) {
        Log.i(TAG, "openOrClose index = " + index);
        TextStyle textStyle = mTextEditorViewModel.getTextStyleLiveData().getValue();
        switch (index) {
            case Constants.NoteEditMenuIndex.FONT:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_font, this);
                mFontDataBinding = DataBindingUtil.inflate(layoutInflater, R.layout.editor_panel_font,this, true);
                mFontDataBinding.setViewModel(mTextEditorViewModel);
                mFontDataBinding.setClick(this);
                updateFontByTextStyle(textStyle);
                invalidate();
                break;
            case Constants.NoteEditMenuIndex.PARAGRAPH:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_paragraph, this);
                mParagraphDataBinding = DataBindingUtil.inflate(layoutInflater, R.layout.editor_panel_paragraph,this, true);
                mParagraphDataBinding.setViewModel(mTextEditorViewModel);
                mParagraphDataBinding.setClick(this);
                updateParagraphByTextStyle(textStyle);
                break;
            case Constants.NoteEditMenuIndex.IMAGE:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_image, this);
                mImageDataBinding = DataBindingUtil.inflate(layoutInflater, R.layout.editor_panel_image,this, true);
                mImageDataBinding.setClick(this);
                break;
            case Constants.NoteEditMenuIndex.MORE:
                removeAllViews();
                setCurrentIndex(index);
                inflate(mContext, R.layout.editor_panel_more, this);
                break;
            default:
                setVisibility(GONE);
                MoUtils.showSoftInput();
                mCurrentOpenIndex = index;
                break;
        }
    }

    private void setCurrentIndex(int index) {
        int visibility = getVisibility();
        if (mCurrentOpenIndex == index && visibility == VISIBLE) {
            setVisibility(GONE);
            mCurrentOpenIndex = Constants.NoteEditMenuIndex.DEFAULT;
            MoUtils.showSoftInput();
        } else {
            MoUtils.hideSoftInput();
            ThreadManager.getInstance().runOnMainDelay(() -> setVisibility(VISIBLE), SOFT_INPUT_TIME);
            mCurrentOpenIndex = index;
        }
    }

    @Override
    public void clickTextBold() {
        Log.i(TAG,"clickTextBold");
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textBold();
    }

    @Override
    public void clickTextItalic() {
        Log.i(TAG,"clickTextItalic");
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textItalic();
    }

    @Override
    public void clickTextUnderline() {
        Log.i(TAG,"clickTextUnderline");
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textUnderline();
    }

    @Override
    public void clickTextStrikethrough() {
        Log.i(TAG,"clickTextStrikethrough");
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.textStrikethrough();
    }

    @Override
    public void clickTextForeColor(int color) {
        Log.i(TAG,"clickTextForeColor");
        if (webViewBridge == null) {
            return;
        }
        int contextColor = mContext.getColor(COLOR_LIST[color]);
        webViewBridge.textForeColor(ColorUtils.toHexEncoding(contextColor));
    }

    @Override
    public void clickTextMarkerColor(int color) {
        Log.i(TAG,"clickTextBackColor");
        if (webViewBridge == null) {
            return;
        }
        int contextColor = mContext.getColor(BACK_COLOR_LIST[color]);
        webViewBridge.textBackColor(ColorUtils.toHexEncoding(contextColor));
    }

    @Override
    public void clickTextHeading(String heading) {
        Log.i(TAG,"clickTextHeading");
        if (webViewBridge == null) {
            return;
        }
        switch (heading) {
            case H1:
                webViewBridge.heading1();
                break;
            case H2:
                webViewBridge.heading2();
                break;
            case H3:
                webViewBridge.heading3();
                break;
            case H4:
                webViewBridge.heading4();
                break;
            default:
                webViewBridge.paragraph();
                break;
        }
    }

    @Override
    public void clickParagraphAlign(String align) {
        Log.i(TAG,"clickParagraphAlign");
        if (webViewBridge == null) {
            return;
        }
        switch (align) {
            case ALIGN_LEFT:
                webViewBridge.justifyLeft();
                break;
            case ALIGN_CENTER:
                webViewBridge.justifyCenter();
                break;
            case ALIGN_RIGHT:
                webViewBridge.justifyRight();
                break;
            default:
                webViewBridge.justifyFull();
                break;
        }
    }

    @Override
    public void clickParagraphList(String type) {
        Log.i(TAG,"clickParagraphList");
        if (webViewBridge == null) {
            return;
        }
        switch (type) {
            case LIST_DISORDER:
                webViewBridge.bulletedList();
                break;
            case LIST_ORDER:
                webViewBridge.numberedList();
                break;
            default:
                break;
        }
    }

    @Override
    public void clickParagraphIntent() {
        Log.i(TAG,"clickParagraphIntent");
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.indent();
    }

    @Override
    public void clickParagraphOutdent() {
        Log.i(TAG,"clickParagraphOutdent");
        if (webViewBridge == null) {
            return;
        }
        webViewBridge.outdent();
    }

    @Override
    public void clickTakePhoto() {
        // 申请打开相机的权限
        int permissionCode = ContextCompat.checkSelfPermission(mContext, Manifest.permission.CAMERA);
        if (permissionCode == PERMISSION_GRANTED) {
            // 已申请权限,打开相机
            ImageHelper.takePhoto();
        } else {
            // 动态申请权限
            Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
            ActivityCompat.requestPermissions(currentActivity,  new String[]{Manifest.permission.CAMERA}, REQUEST_CODE_CAMERA);
        }
    }

    @Override
    public void clickGallery() {
        // 申请打开图库的权限
        int permissionCode = ContextCompat.checkSelfPermission(mContext, Manifest.permission.READ_EXTERNAL_STORAGE);
        if (permissionCode == PERMISSION_GRANTED) {
            // 已申请权限,打开图库
            ImageHelper.selectPicture();
        } else {
            // 动态申请权限
            Activity currentActivity = MoActivityManager.getInstance().getCurrentActivity();
            ActivityCompat.requestPermissions(currentActivity,  new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_CODE_PHOTO);
        }
    }
}
