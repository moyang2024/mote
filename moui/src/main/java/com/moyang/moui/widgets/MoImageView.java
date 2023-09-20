package com.moyang.moui.widgets;


import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

import com.moyang.moui.R;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/3 17:15
 */
public class MoImageView extends AppCompatImageView {

    private Path mClipPath;
    private RectF mRectF;
    private final int mRadius;
    private Paint mPaint;

    public MoImageView(Context context) {
        this(context, null);
    }

    public MoImageView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MoImageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        @SuppressLint("CustomViewStyleable")
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.MoImageView);
        mRadius = typedArray.getInt(R.styleable.MoImageView_moRadius, 0);
        typedArray.recycle();
        init();
    }

    private void init() {
        mPaint = new Paint();
        mPaint.setAntiAlias(true);
        mPaint.setDither(true);
        mClipPath = new Path();
        mRectF = new RectF();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        mClipPath.reset();
        mRectF.set(0, 0, getWidth(), getHeight());
        mClipPath.addRoundRect(mRectF, mRadius, mRadius, Path.Direction.CW);
        canvas.clipPath(mClipPath);
        canvas.drawRect(mRectF, mPaint);
        super.onDraw(canvas);
    }
}
