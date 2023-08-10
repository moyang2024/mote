package com.moyang.mote.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.OverScroller;

import androidx.core.view.ViewCompat;

import com.moyang.mote.R;
import com.moyang.mote.home.notelist.SwipeListener;

/**
 * @Description: 列表侧滑item布局
 * @author: moyang
 * @date: 2023/3/13 23:26
 */
public class SwipeItemLayout extends FrameLayout {

    private static final String TAG = "SwipeItemLayout";
    private LinearLayout mMainItemView;
    private SwipeMenuView mLeftMenuView;
    private SwipeMenuView mRightMenuView;

    private final int mScaledTouchSlop;
    private final OverScroller mScroller;
    private VelocityTracker mVelocityTracker;
    private final int mScaledMinimumFlingVelocity;
    private final int mScaledMaximumFlingVelocity;

    private int mLastX;
    private int mLastY;

    private boolean mIsLeft;
    /**
     * 是否正在侧滑
     */
    boolean mIsSwiping;
    /**
     * 侧滑事件回调监听
     */
    private SwipeListener mSwipeListener;

    public SwipeItemLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SwipeItemLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);

        ViewConfiguration configuration = ViewConfiguration.get(getContext());
        mScaledTouchSlop = configuration.getScaledTouchSlop();
        mScaledMinimumFlingVelocity = configuration.getScaledMinimumFlingVelocity();
        mScaledMaximumFlingVelocity = configuration.getScaledMaximumFlingVelocity();

        mScroller = new OverScroller(getContext());
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        mLeftMenuView = findViewById(R.id.swipe_left);
        mMainItemView = findViewById(R.id.note_item);
        mRightMenuView = findViewById(R.id.swipe_right);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        int action = event.getAction();
        boolean isIntercept = super.onInterceptTouchEvent(event);
        Log.i("moyang99", "isIntercept == " + isIntercept + " action == " + event.getAction() + getParent());
        //检查速度测量器，如果为null，获得一个
        if (mVelocityTracker == null) {
            mVelocityTracker = VelocityTracker.obtain();
        }
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                mLastX = (int)event.getX();
                mLastY = (int)event.getY();
                break;
            case MotionEvent.ACTION_MOVE:
                mVelocityTracker.computeCurrentVelocity(1000, mScaledMaximumFlingVelocity);
                return isSlide(event);
            case MotionEvent.ACTION_UP: {
                return false;
            }
            case MotionEvent.ACTION_CANCEL: {
                if (!mScroller.isFinished()) {
                    mScroller.abortAnimation();
                }
                return false;
            }
            default:
                break;
        }
        return isIntercept;
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        return super.dispatchTouchEvent(event);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (mVelocityTracker == null) {
            mVelocityTracker = VelocityTracker.obtain();
        }
        mVelocityTracker.addMovement(event);
        int action = event.getAction();
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        switch (action) {
            case MotionEvent.ACTION_DOWN: {
                // ？？？ 为什么不走
//                mLastX = (int)event.getX();
//                mLastY = (int)event.getY();
                break;
            }
            case MotionEvent.ACTION_MOVE: {
                int disX = (int)(mLastX - event.getX());
                int disY = (int)(mLastY - event.getY());

                if (!mIsSwiping && Math.abs(disX) > mScaledTouchSlop && Math.abs(disX) > Math.abs(disY)) {
                    mIsSwiping = true;
                }
                // 判断边界
                boolean isRightRange = getScrollX() + disX <= getRightMenuWidth()
                        && getScrollX() + disX > 0;
                boolean isLeftRange = getScrollX() + disX >= -getLeftMenuWidth()
                        && getScrollX() + disX < 0;

                if (mIsSwiping && ((isLeftRange && !isRightMenuSwiped())
                        || (isRightRange && !isLeftMenuSwiped()))) {
                    mIsLeft = isLeftRange;
                    // 随手指滑动
                    scrollBy(disX, 0);
                }
                mLastX = (int)event.getX();
                mLastY = (int)event.getY();
                break;
            }
            case MotionEvent.ACTION_UP: {
                mIsSwiping = false;
                mVelocityTracker.computeCurrentVelocity(1000, mScaledMaximumFlingVelocity);
                int velocityX = (int)mVelocityTracker.getXVelocity();
                int velocity = Math.abs(velocityX);
                if (isLeft()) {
                    // 向左侧滑达到侧滑最低速度，则打开
                    if (isOpenLeftMenu()) {
                        int duration = getSwipeDuration(event, velocity);
                        smoothOpenMenu(duration);
                    } else {
                        // 向右侧滑达到侧滑最低速度，则关闭
                        smoothCloseMenu();
                    }
                } else {
                    // 向左侧滑达到侧滑最低速度，则打开
                    if (isOpenRightMenu()) {
                        int duration = getSwipeDuration(event, velocity);
                        smoothOpenMenu(duration);
                    } else {
                        // 向右侧滑达到侧滑最低速度，则关闭
                        smoothCloseMenu();
                    }
                }
                ViewCompat.postInvalidateOnAnimation(this);
                mVelocityTracker.clear();
                mVelocityTracker.recycle();
                mVelocityTracker = null;
                break;
            }
            case MotionEvent.ACTION_CANCEL: {
                mIsSwiping = false;
                if (!mScroller.isFinished()) {
                    mScroller.abortAnimation();
                }
                break;
            }
            default:
                break;
        }
        return super.onTouchEvent(event);
    }



    @Override
    public void computeScroll() {
        if (mScroller.computeScrollOffset()) {
            if (!isLeft()) {
                scrollTo(Math.abs(mScroller.getCurrX()), 0);
            } else {
                scrollTo(-Math.abs(mScroller.getCurrX()), 0);
            }
            invalidate();
        }
    }

    private boolean isLeft() {
        return mIsLeft;
    }

    private boolean isSlide(MotionEvent event) {
        // 此处有俩判断，满足其一则认为是侧滑：
        // 1.如果x方向速度大于y方向速度，且大于最小速度限制；
        // 2.如果x方向的侧滑距离大于y方向滑动距离，且x方向达到最小滑动距离；
        float xVelocity = mVelocityTracker.getXVelocity();
        float yVelocity = mVelocityTracker.getYVelocity();
        int disX = (int)(event.getX() - mLastX);
        int disY = (int)(event.getY() - mLastY);
        boolean flag1 = Math.abs(xVelocity) > mScaledMinimumFlingVelocity
                && Math.abs(xVelocity) > Math.abs(yVelocity);
        boolean flag2 = Math.abs(disX) > mScaledTouchSlop
                && Math.abs(disX) > Math.abs(disY);
        Log.i(TAG, "isSlide == " + (flag1 || flag2));
        return flag1 || flag2;
    }

    private boolean isMenuSwiped() {
        return isLeftMenuSwiped() || isRightMenuSwiped();
    }

    private boolean isLeftMenuSwiped() {
        return mLeftMenuView != null && mLeftMenuView.isSwiped();
    }

    private boolean isRightMenuSwiped() {
        return mRightMenuView != null && mRightMenuView.isSwiped();
    }

    private boolean isMenuOpened() {
        return isLeftMenuOpened() ||isRightMenuOpened();
    }

    private boolean isLeftMenuOpened() {
        return -getScrollX() <= getLeftMenuWidth() && getLeftMenuWidth() != 0;
    }

    private boolean isRightMenuOpened() {
        return getScrollX() >= getRightMenuWidth() && getRightMenuWidth() != 0;
    }


    private boolean isOpenLeftMenu() {
        int scrollX = getScrollX();
        return mVelocityTracker.getXVelocity() > mScaledMinimumFlingVelocity || -scrollX >= getLeftMenuWidth() / 2;
    }

    private boolean isOpenRightMenu() {
        Log.i(TAG, "isOpenRightMenu" + mVelocityTracker.getXVelocity());
        int scrollX = getScrollX();
        return mVelocityTracker.getXVelocity() < -mScaledMinimumFlingVelocity || scrollX >= getRightMenuWidth() / 2;
    }

    public void smoothOpenMenu(int duration) {
        Log.i(TAG, "smoothOpenMenu");
        if (mSwipeListener != null) {
            mSwipeListener.swipeToOpen(this);
        }
        int scrollX = getScrollX();
        SwipeMenuView swipeMenuView = getMenuView();
        if (swipeMenuView != null) {
            swipeMenuView.autoOpenMenu(mScroller, scrollX, duration);
        }
    }

    public void smoothCloseMenu() {
        Log.i(TAG, "smoothCloseMenu");
        int scrollX = getScrollX();
        SwipeMenuView swipeMenuView = getMenuView();
        if (swipeMenuView != null) {
            swipeMenuView.autoCloseMenu(mScroller, scrollX);
        }
        invalidate();
        if (mSwipeListener != null) {
            mSwipeListener.swipeToClose(this);
        }
    }

    private int getSwipeDuration(MotionEvent ev, int velocity) {
        int sx = getScrollX();
        int dx = (int)(ev.getX() - sx);
        final int width = getMenuViewWidth();
        final int halfWidth = width / 2;
        final float distanceRatio = Math.min(1f, 1.0f * Math.abs(dx) / width);
        final float distance = halfWidth + halfWidth * distanceInfluenceForSnapDuration(distanceRatio);
        int duration;
        if (velocity > 0) {
            duration = 4 * Math.round(1000 * Math.abs(distance / velocity));
        } else {
            final float pageDelta = (float)Math.abs(dx) / width;
            duration = (int)((pageDelta + 1) * 100);
        }
        duration = Math.min(duration, 200);
        return duration;
    }

    private float distanceInfluenceForSnapDuration(float f) {
        f -= 0.5f;
        // center the values about 0.
        f *= 0.3f * Math.PI / 2.0f;
        return (float)Math.sin(f);
    }

    private SwipeMenuView getMenuView() {
        return isLeft() ? mLeftMenuView : mRightMenuView;
    }

    private int getMenuViewWidth() {
        return isLeft() ? mLeftMenuView.getWidth() : mRightMenuView.getWidth();
    }

    private int getLeftMenuWidth() {
        if (mLeftMenuView == null) {
            return 0;
        }
        return mLeftMenuView.getWidth();
    }

    private int getRightMenuWidth() {
        if (mRightMenuView == null) {
            return 0;
        }
        return mRightMenuView.getWidth();
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int contentViewHeight;
        if (mMainItemView != null) {
            int contentViewWidth = mMainItemView.getMeasuredWidthAndState();
            contentViewHeight = mMainItemView.getMeasuredHeightAndState();
            FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams)mMainItemView.getLayoutParams();
            int start = getPaddingLeft();
            int top = getPaddingTop() + lp.topMargin;
            mMainItemView.layout(start, top, start + contentViewWidth, top + contentViewHeight);
        }

        if (mLeftMenuView != null) {
            int menuViewWidth = 200;
            int menuViewHeight = mLeftMenuView.getMeasuredWidthAndState();
            FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams)mLeftMenuView.getLayoutParams();
            int top = getPaddingTop() + lp.topMargin;
            mLeftMenuView.layout(-menuViewWidth, top, 0, top + menuViewHeight);
        }

        if (mRightMenuView != null) {
            int menuViewWidth = mRightMenuView.getMeasuredWidthAndState();
            int menuViewHeight = mRightMenuView.getMeasuredHeightAndState();
            FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams)mRightMenuView.getLayoutParams();
            int top = getPaddingTop() + lp.topMargin;

            int parentViewWidth = getMeasuredWidthAndState();
            mRightMenuView.layout(parentViewWidth, top, parentViewWidth + menuViewWidth, top + menuViewHeight);
        }
    }

    public void setSwipeListener(SwipeListener swipeListener) {
        this.mSwipeListener = swipeListener;
    }
}
