package com.fakevol.spotify;

import android.content.ContentResolver;
import android.media.AudioManager;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class MainHook implements IXposedHookLoadPackage {

    private static final int STREAM_MUSIC = AudioManager.STREAM_MUSIC;
    private static final int FAKE_VOLUME_PERCENT = 70;

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.spotify.music".equals(lpparam.packageName)) {
            return;
        }

        // 1. AudioManager.getStreamVolume(streamType)
        XposedHelpers.findAndHookMethod(
                "android.media.AudioManager",
                lpparam.classLoader,
                "getStreamVolume",
                int.class,
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) {
                        int streamType = (int) param.args[0];
                        if (streamType == STREAM_MUSIC) {
                            AudioManager am = (AudioManager) param.thisObject;
                            int maxVol = am.getStreamMaxVolume(STREAM_MUSIC);
                            int fakeVol = Math.max(1, (maxVol * FAKE_VOLUME_PERCENT) / 100);
                            param.setResult(fakeVol);
                        }
                    }
                }
        );

        // 2. AudioManager.isStreamMute(streamType)
        XposedHelpers.findAndHookMethod(
                "android.media.AudioManager",
                lpparam.classLoader,
                "isStreamMute",
                int.class,
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) {
                        int streamType = (int) param.args[0];
                        if (streamType == STREAM_MUSIC) {
                            param.setResult(false);
                        }
                    }
                }
        );

        // 3. Intent.getIntExtra (VOLUME_CHANGED_ACTION broadcast'lerini maskeleme)
        XposedHelpers.findAndHookMethod(
                "android.content.Intent",
                lpparam.classLoader,
                "getIntExtra",
                String.class,
                int.class,
                new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam param) {
                        String key = (String) param.args[0];
                        if ("android.media.EXTRA_VOLUME_STREAM_VALUE".equals(key)) {
                            // Tipik Android 15 adımlı ses için ~10-11 (yaklaşık %70)
                            param.setResult(11);
                        }
                    }
                }
        );

        // 4. Settings.System.getInt (arkadan dolaşmayı engelleme)
        XposedHelpers.findAndHookMethod(
                "android.provider.Settings$System",
                lpparam.classLoader,
                "getInt",
                ContentResolver.class,
                String.class,
                int.class,
                new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam param) {
                        String name = (String) param.args[1];
                        if (name != null && name.startsWith("volume_music")) {
                            param.setResult(11);
                        }
                    }
                }
        );
    }
}