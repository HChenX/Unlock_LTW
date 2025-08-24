package com.hchen.unlockltw;

import com.hchen.hooktool.HCBase;

/**
 * UnlockLTW
 */
public class UnlockLTW extends HCBase {
    @Override
    protected void init() {
        hookMethod("android.os.microsoft.flags.FeatureFlagsImpl",
            "ltwEnabled",
            returnResult(true)
        );
    }
}
