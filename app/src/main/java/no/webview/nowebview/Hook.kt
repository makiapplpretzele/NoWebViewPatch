package no.webview.nowebview

import android.app.AndroidAppHelper
import android.content.res.Resources
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.IXposedHookZygoteInit
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers
import de.robv.android.xposed.callbacks.XC_LoadPackage

class MainHook : IXposedHookLoadPackage {
    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam?) {
        val ctx = AndroidAppHelper.currentApplication()

        val packageName = lpparam?.packageName ?: "---"
        Log.d("--XPOSED TEST--", packageName + ":${ctx != null}")

        if (lpparam != null) {
            val webViewClass =
                XposedHelpers.findClass("android.webkit.WebView", lpparam.classLoader)

            XposedBridge.hookAllMethods(webViewClass, "loadUrl", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam?) {
                    val url = param?.args?.get(0).toString()

                    Log.d("---URL-TEST---", url)
                    param?.args?.set(0, "about:blank")
                }

            })

            if (ctx != null) {
                Handler(Looper.getMainLooper()).post {
                    // Toast.makeText(ctx, packageName, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}