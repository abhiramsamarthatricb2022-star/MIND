package com.farmfeed.pro.ui.adapters;

import java.lang.System;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/farmfeed/pro/ui/adapters/AnimalAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/farmfeed/pro/data/model/AnimalType;", "Lcom/farmfeed/pro/ui/adapters/AnimalAdapter$ViewHolder;", "onSelected", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "selectedType", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setSelected", "type", "AnimalDiffCallback", "ViewHolder", "app_debug"})
public final class AnimalAdapter extends androidx.recyclerview.widget.ListAdapter<com.farmfeed.pro.data.model.AnimalType, com.farmfeed.pro.ui.adapters.AnimalAdapter.ViewHolder> {
    private final kotlin.jvm.functions.Function1<com.farmfeed.pro.data.model.AnimalType, kotlin.Unit> onSelected = null;
    private com.farmfeed.pro.data.model.AnimalType selectedType;
    
    public AnimalAdapter(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super com.farmfeed.pro.data.model.AnimalType, kotlin.Unit> onSelected) {
        super(null);
    }
    
    public final void setSelected(@org.jetbrains.annotations.Nullable
    com.farmfeed.pro.data.model.AnimalType type) {
    }
    
    @org.jetbrains.annotations.NotNull
    @java.lang.Override
    public com.farmfeed.pro.ui.adapters.AnimalAdapter.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull
    com.farmfeed.pro.ui.adapters.AnimalAdapter.ViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/farmfeed/pro/ui/adapters/AnimalAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/farmfeed/pro/databinding/ItemAnimalBinding;", "(Lcom/farmfeed/pro/databinding/ItemAnimalBinding;)V", "getBinding", "()Lcom/farmfeed/pro/databinding/ItemAnimalBinding;", "app_debug"})
    public static final class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull
        private final com.farmfeed.pro.databinding.ItemAnimalBinding binding = null;
        
        public ViewHolder(@org.jetbrains.annotations.NotNull
        com.farmfeed.pro.databinding.ItemAnimalBinding binding) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.farmfeed.pro.databinding.ItemAnimalBinding getBinding() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/farmfeed/pro/ui/adapters/AnimalAdapter$AnimalDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/farmfeed/pro/data/model/AnimalType;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_debug"})
    static final class AnimalDiffCallback extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.farmfeed.pro.data.model.AnimalType> {
        
        public AnimalDiffCallback() {
            super();
        }
        
        @java.lang.Override
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull
        com.farmfeed.pro.data.model.AnimalType oldItem, @org.jetbrains.annotations.NotNull
        com.farmfeed.pro.data.model.AnimalType newItem) {
            return false;
        }
        
        @java.lang.Override
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull
        com.farmfeed.pro.data.model.AnimalType oldItem, @org.jetbrains.annotations.NotNull
        com.farmfeed.pro.data.model.AnimalType newItem) {
            return false;
        }
    }
}