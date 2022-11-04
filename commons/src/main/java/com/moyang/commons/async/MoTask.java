package com.moyang.commons.async;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Description: 自定义task
 * @author: moyang
 * @date: 2022/11/3 23:26
 */
public class MoTask implements Comparable<MoTask>{

    private Runnable runnable;

    private int priority;

    private int taskId;

    private int contentIndex;

    private MoFutureTask moFutureTask;

    private MoAsyncTask moAsyncTask;

    private static final AtomicInteger MO_TASK_ID = new AtomicInteger(0);

    private final AtomicBoolean mCancelled = new AtomicBoolean();

    public MoTask() {
        if (taskId == 0) {
            taskId = MO_TASK_ID.incrementAndGet();
        }
    }

    @Override
    public int compareTo(MoTask o) {
        if (o == null) {
            return -1;
        }
        return Integer.compare(o.priority, this.priority);
    }

    public Runnable getRunnable() {
        return runnable;
    }

    public int getPriority() {
        return priority;
    }

    public int getTaskId() {
        return taskId;
    }

    public int getContentIndex() {
        return contentIndex;
    }

    public MoFutureTask getMoFutureTask() {
        return moFutureTask;
    }

    public MoAsyncTask getMoAsyncTask() {
        return moAsyncTask;
    }

    public static class Builder {

        private Runnable runnable;

        private int priority;

        private int contentIndex;

        private MoFutureTask moFutureTask;

        private MoAsyncTask moAsyncTask;

        public Builder() {
        }

        public Builder setRunnable(Runnable runnable) {
            this.runnable = runnable;
            return this;
        }

        public Builder setPriority(int priority) {
            this.priority = priority;
            return this;
        }

        public Builder setContent(int content) {
            this.contentIndex = content;
            return this;
        }

        public Builder setMoFutureTask(MoFutureTask moFutureTask) {
            this.moFutureTask = moFutureTask;
            return this;
        }

        public Builder setMoAsyncTask(MoAsyncTask moAsyncTask) {
            this.moAsyncTask = moAsyncTask;
            return this;
        }

        public MoTask build() {
            MoTask moTask = new MoTask();
            moTask.runnable = this.runnable;
            moTask.moAsyncTask = this.moAsyncTask;
            moTask.priority = this.priority;
            moTask.contentIndex = this.contentIndex;
            moTask.moFutureTask = this.moFutureTask;
            return moTask;
        }

    }
}
