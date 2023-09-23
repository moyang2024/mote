package com.moyang.mote.send.option;

import android.graphics.drawable.Drawable;

import java.util.Objects;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/17 15:41
 */
public class MoShareOption {

    private int optId;

    private String optName;

    private Drawable optIcon;

    public MoShareOption(int optId, String optName) {
        this.optId = optId;
        this.optName = optName;
    }

    public void setOptIcon(Drawable optIcon) {
        this.optIcon = optIcon;
    }

    public Drawable getOptIcon() {
        return optIcon;
    }

    public int getOptId() {
        return optId;
    }

    public String getOptName() {
        return optName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MoShareOption)) {
            return false;
        }

        MoShareOption that = (MoShareOption) o;

        if (optId != that.optId) {
            return false;
        }
        return Objects.equals(optName, that.optName);
    }

    @Override
    public int hashCode() {
        int result = optId;
        result = 31 * result + (optName != null ? optName.hashCode() : 0);
        return result;
    }
}
