package com.hchen.unlockltw;

import static com.hchen.hooktool.HCInit.LOG_D;
import static com.hchen.hooktool.HCInit.LOG_I;

import androidx.annotation.NonNull;

import com.hchen.hooktool.HCEntrance;
import com.hchen.hooktool.HCInit;

import java.util.Objects;

import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * InitHook
 */
public class InitHook extends HCEntrance {
    @NonNull
    @Override
    public HCInit.BasicData initHC(@NonNull HCInit.BasicData basicData) {
        return basicData.setTag("Unlock LTW")
            .setLogLevel(BuildConfig.DEBUG ? LOG_D : LOG_I)
            .setModulePackageName(BuildConfig.APPLICATION_ID)
            .setLogExpandPath("com.hchen.unlockltw");
    }

    @NonNull
    @Override
    public String[] ignorePackageNameList() {
        return new String[]{
            "com.google.android.webview",
            "com.miui.contentcatcher"
        };
    }

    @Override
    public void onLoadPackage(@NonNull XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
        if (Objects.equals(loadPackageParam.packageName, "android")) {
            HCInit.initLoadPackageParam(loadPackageParam);
            new UnlockLTW().onLoadPackage();
        }
    }
}
