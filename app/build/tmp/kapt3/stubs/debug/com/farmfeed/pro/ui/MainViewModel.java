package com.farmfeed.pro.ui;

import java.lang.System;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/farmfeed/pro/ui/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "dao", "Lcom/farmfeed/pro/data/AnimalProfileDao;", "(Lcom/farmfeed/pro/data/AnimalProfileDao;)V", "allProfiles", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/farmfeed/pro/data/model/AnimalProfile;", "getAllProfiles", "()Lkotlinx/coroutines/flow/StateFlow;", "addProfile", "", "profile", "app_debug"})
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    private final com.farmfeed.pro.data.AnimalProfileDao dao = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.farmfeed.pro.data.model.AnimalProfile>> allProfiles = null;
    
    public MainViewModel(@org.jetbrains.annotations.NotNull
    com.farmfeed.pro.data.AnimalProfileDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.farmfeed.pro.data.model.AnimalProfile>> getAllProfiles() {
        return null;
    }
    
    public final void addProfile(@org.jetbrains.annotations.NotNull
    com.farmfeed.pro.data.model.AnimalProfile profile) {
    }
}