package com.moyang.mote.commons;


import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

import com.moyang.mote.home.notelist.MoteListAdapter;

/**
 * @author moyang
 */
public class CommonViewHolder extends RecyclerView.ViewHolder {
    public final MoteListAdapter.NoteItemView noteItemView;
    ViewDataBinding binding;

    public CommonViewHolder(MoteListAdapter.NoteItemView noteItemView, @NonNull ViewDataBinding binding) {
        super(binding.getRoot());
        this.noteItemView = noteItemView;
        this.binding = binding;
    }
}
