package com.farmfeed.pro.ui.adapters;

import java.lang.System;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/farmfeed/pro/ui/adapters/IngredientAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/farmfeed/pro/ui/adapters/IngredientAdapter$ViewHolder;", "animalType", "Lcom/farmfeed/pro/data/model/AnimalType;", "(Lcom/farmfeed/pro/data/model/AnimalType;)V", "ingredients", "", "Lcom/farmfeed/pro/data/model/FeedIngredient;", "getItemCount", "", "getSelectedIngredients", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ViewHolder", "app_debug"})
public final class IngredientAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.farmfeed.pro.ui.adapters.IngredientAdapter.ViewHolder> {
    private final com.farmfeed.pro.data.model.AnimalType animalType = null;
    private final java.util.List<com.farmfeed.pro.data.model.FeedIngredient> ingredients = null;
    
    public IngredientAdapter(@org.jetbrains.annotations.Nullable
    com.farmfeed.pro.data.model.AnimalType animalType) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.farmfeed.pro.data.model.FeedIngredient> getSelectedIngredients() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    @java.lang.Override
    public com.farmfeed.pro.ui.adapters.IngredientAdapter.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull
    com.farmfeed.pro.ui.adapters.IngredientAdapter.ViewHolder holder, int position) {
    }
    
    @java.lang.Override
    public int getItemCount() {
        return 0;
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/farmfeed/pro/ui/adapters/IngredientAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/farmfeed/pro/databinding/ItemIngredientBinding;", "(Lcom/farmfeed/pro/databinding/ItemIngredientBinding;)V", "getBinding", "()Lcom/farmfeed/pro/databinding/ItemIngredientBinding;", "app_debug"})
    public static final class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull
        private final com.farmfeed.pro.databinding.ItemIngredientBinding binding = null;
        
        public ViewHolder(@org.jetbrains.annotations.NotNull
        com.farmfeed.pro.databinding.ItemIngredientBinding binding) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.farmfeed.pro.databinding.ItemIngredientBinding getBinding() {
            return null;
        }
    }
}