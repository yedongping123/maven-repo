package com.myupport.myreposdk.lib;

import android.content.Context;

/**
 * 对外公开的 SDK 入口类，提供若干 public 方法供宿主 App 调用。
 */
public final class MyRepoSdk {

    private static volatile boolean initialized;

    private MyRepoSdk() {}

    /**
     * 初始化 SDK，建议在 {@link android.app.Application#onCreate()} 中调用。
     */
    public static void initialize(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context == null");
        }
        initialized = true;
    }

    /** 是否已完成 {@link #initialize(Context)}。 */
    public static boolean isInitialized() {
        return initialized;
    }

    /** SDK 版本标识（可与 {@code versionName} 或业务版本对齐）。 */
    public static String getSdkVersion() {
        return "1.0.0";
    }

    /** 示例 API：原样返回入参，便于联调与单测。 */
    public static String echo(String message) {
        return message == null ? "" : message;
    }

    /** 清除初始化状态，例如用户登出或测试重置。 */
    public static void reset() {
        initialized = false;
    }
}
