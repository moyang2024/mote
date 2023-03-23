package com.moyang.mote.ui;

import static com.moyang.commons.constant.Constants.NoteEditMenuIndex.DEFAULT;
import static com.moyang.commons.constant.Constants.NoteEditMenuIndex.FONT;
import static com.moyang.commons.constant.Constants.NoteEditMenuIndex.IMAGE;
import static com.moyang.commons.constant.Constants.NoteEditMenuIndex.MORE;
import static com.moyang.commons.constant.Constants.NoteEditMenuIndex.PARAGRAPH;
import static com.moyang.commons.constant.Constants.NoteEditMenuIndex.TODO;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import com.moyang.mote.R;
import com.moyang.mote.edit.OnEditorMenuClick;

/**
 * @Description: 自定义编辑菜单
 * @author: moyang
 * @date: 2022/11/13 19:43
 */
public class MoEditorMenu extends LinearLayout implements View.OnClickListener {
    private static final String TAG = "MoEditorMenu";
    private final Context mContext;

    private int mCurrentOpenIndex = DEFAULT;;

    private OnEditorMenuClick mEditorMenuClick;

    private ImageView todoBtn;
    private ImageView fontBtn;
    private ImageButton imageBtn;
    private ImageButton paragraphBtn;
    private ImageButton moreBtn;
    private ImageButton doneBtn;

    public MoEditorMenu(Context context) {
        super(context);
        mContext = context;
    }

    public MoEditorMenu(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mContext = context;
    }

    @Override
    protected void onFinishInflate() {
        inflate(mContext, R.layout.mo_editor_menu, this);
        super.onFinishInflate();
    }

    public void init(OnEditorMenuClick editorMenuClick) {
        mEditorMenuClick = editorMenuClick;
        initViewAndListener();
    }

    private void initViewAndListener() {
        todoBtn = findViewById(R.id.editor_todo_btn);
        todoBtn.setOnClickListener(this);
        fontBtn = findViewById(R.id.editor_font_btn);
        fontBtn.setOnClickListener(this);
        imageBtn = findViewById(R.id.editor_image_btn);
        imageBtn.setOnClickListener(this);
        paragraphBtn = findViewById(R.id.editor_paragraph_btn);
        paragraphBtn.setOnClickListener(this);
        moreBtn = findViewById(R.id.editor_more_btn);
        moreBtn.setOnClickListener(this);
        doneBtn = findViewById(R.id.editor_done_btn);
        doneBtn.setOnClickListener(this);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.editor_todo_btn:
                changeSelect(todoBtn);
                mCurrentOpenIndex = TODO;
                mEditorMenuClick.clickCheckList();
                break;
            case R.id.editor_font_btn:
                mCurrentOpenIndex = FONT;
                changeSelect(fontBtn);
                mEditorMenuClick.clickFont();
                break;
            case R.id.editor_paragraph_btn:
                changeSelect(paragraphBtn);
                mCurrentOpenIndex = PARAGRAPH;
                mEditorMenuClick.clickParagraph();
                break;
            case R.id.editor_image_btn:
                changeSelect(imageBtn);
                mCurrentOpenIndex = IMAGE;
                mEditorMenuClick.clickAddImage();
                break;
            case R.id.editor_more_btn:
                changeSelect(moreBtn);
                mCurrentOpenIndex = MORE;
                mEditorMenuClick.clickMore();
                break;
            default:
                mCurrentOpenIndex = DEFAULT;
                mEditorMenuClick.clickDone();
                break;

        }
    }

    private void changeSelect(ImageView btn) {
        changeUnSelect();
        boolean selected = btn.isSelected();
        btn.setSelected(!selected);
    }

   private void changeUnSelect() {
        fontBtn.setSelected(false);
        paragraphBtn.setSelected(false);
        imageBtn.setSelected(false);
        moreBtn.setSelected(false);
   }

    public void reset() {
        changeUnSelect();
        mCurrentOpenIndex = DEFAULT;
    }
}
