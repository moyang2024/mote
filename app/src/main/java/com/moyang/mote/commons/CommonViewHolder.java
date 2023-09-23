package com.moyang.mote.commons;


import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/**
 * @author moyang
 */
public class CommonViewHolder extends RecyclerView.ViewHolder {
    ViewDataBinding binding;

    public CommonViewHolder(@NonNull ViewDataBinding binding) {
        super(binding.getRoot());
        this.binding = binding;
    }

    public BaseItemView getBindItemView() {
        return null;
    }

    public static interface BaseItemView{};
}
