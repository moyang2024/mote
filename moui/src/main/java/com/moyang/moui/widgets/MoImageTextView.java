package com.moyang.moui.widgets;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.Gravity;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.moyang.moui.R;

/**
 * @Description: 图标+描述
 * @author: moyang
 * @date: 2023/9/8 20:56
 */
public class MoImageTextView extends LinearLayout {

    private ImageView mImageView = null;
    private TextView mTextView = null;
    private final int imageId;
    private final int textId;
    private final int textColorId;

    public MoImageTextView(Context context) {
        this(context, null);
    }

    public MoImageTextView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MoImageTextView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        @SuppressLint("CustomViewStyleable")
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.MoImageTextView);
        imageId = typedArray.getResourceId(R.styleable.MoImageTextView_image, -1);
        textId = typedArray.getResourceId(R.styleable.MoImageTextView_text, -1);
        textColorId = typedArray.getResourceId(R.styleable.MoImageTextView_textColor, -1);
        typedArray.recycle();
        init(context);
    }

    private void init(Context context) {
        //设置垂直排序
        this.setOrientation(LinearLayout.VERTICAL);
        //默认设置居中
        this.setGravity(Gravity.CENTER);
        if (mImageView == null) {
            mImageView = new ImageView(context);
        }
        if (mTextView == null) {
            mTextView = new TextView(context);
        }
        this.setText(textId);
        //字体居中
        mTextView.setGravity(Gravity.CENTER);
        this.setTextColor(textColorId);
        this.setImgResource(imageId);
        //将图片控件加入到布局中
        addView(mImageView);
        //将文字控件加入到布局中
        addView(mTextView);
    }

    /**
     * 设置显示的图片
     *
     * @param resourceID 图片ID
     */
    private void setImgResource(int resourceID) {
        if (resourceID == 0) {
            this.mImageView.setImageResource(0);
        } else {
            this.mImageView.setImageResource(resourceID);
        }
    }

    /**
     * 设置显示的文字
     *
     * @param text textId
     */
    public void setText(int text) {
        this.mTextView.setText(text);
    }

    /**
     * 设置字体颜色(默认为黑色)
     *
     * @param color color id
     */
    private void setTextColor(int color) {
        if (color == 0) {
            this.mTextView.setTextColor(Color.BLACK);
        } else {
            this.mTextView.setTextColor(getContext().getColor(color));
        }
    }

}
