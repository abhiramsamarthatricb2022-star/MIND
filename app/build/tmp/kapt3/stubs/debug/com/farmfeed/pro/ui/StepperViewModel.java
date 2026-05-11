package com.farmfeed.pro.ui;

import java.lang.System;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010 \u001a\u0004\u0018\u00010!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0014\u0010&\u001a\u00020#2\f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\f\u00a8\u0006("}, d2 = {"Lcom/farmfeed/pro/ui/StepperViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_selectedIngredients", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/farmfeed/pro/data/model/FeedIngredient;", "milkYield", "", "getMilkYield", "()F", "setMilkYield", "(F)V", "profileName", "", "getProfileName", "()Ljava/lang/String;", "setProfileName", "(Ljava/lang/String;)V", "selectedAnimalType", "Lcom/farmfeed/pro/data/model/AnimalType;", "getSelectedAnimalType", "()Lcom/farmfeed/pro/data/model/AnimalType;", "setSelectedAnimalType", "(Lcom/farmfeed/pro/data/model/AnimalType;)V", "selectedIngredients", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedIngredients", "()Lkotlinx/coroutines/flow/StateFlow;", "weight", "getWeight", "setWeight", "calculateResult", "Lcom/farmfeed/pro/data/model/FeedRecipeResult;", "saveProfile", "", "dao", "Lcom/farmfeed/pro/data/AnimalProfileDao;", "setSelectedIngredients", "ingredients", "app_debug"})
public final class StepperViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.Nullable
    private com.farmfeed.pro.data.model.AnimalType selectedAnimalType;
    private float weight = 400.0F;
    private float milkYield = 10.0F;
    @org.jetbrains.annotations.NotNull
    private java.lang.String profileName = "My Animal";
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.List<com.farmfeed.pro.data.model.FeedIngredient>> _selectedIngredients = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.farmfeed.pro.data.model.FeedIngredient>> selectedIngredients = null;
    
    public StepperViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.farmfeed.pro.data.model.AnimalType getSelectedAnimalType() {
        return null;
    }
    
    public final void setSelectedAnimalType(@org.jetbrains.annotations.Nullable
    com.farmfeed.pro.data.model.AnimalType p0) {
    }
    
    public final float getWeight() {
        return 0.0F;
    }
    
    public final void setWeight(float p0) {
    }
    
    public final float getMilkYield() {
        return 0.0F;
    }
    
    public final void setMilkYield(float p0) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getProfileName() {
        return null;
    }
    
    public final void setProfileName(@org.jetbrains.annotations.NotNull
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.farmfeed.pro.data.model.FeedIngredient>> getSelectedIngredients() {
        return null;
    }
    
    public final void setSelectedIngredients(@org.jetbrains.annotations.NotNull
    java.util.List<com.farmfeed.pro.data.model.FeedIngredient> ingredients) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.farmfeed.pro.data.model.FeedRecipeResult calculateResult() {
        return null;
    }
    
    public final void saveProfile(@org.jetbrains.annotations.NotNull
    com.farmfeed.pro.data.AnimalProfileDao dao) {
    }
}