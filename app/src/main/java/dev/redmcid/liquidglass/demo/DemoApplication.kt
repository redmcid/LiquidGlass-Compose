package dev.redmcid.liquidglass.demo

import android.app.Application

class DemoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppLogger.installCrashReporter(this)
        AppLogger.event(this, "DemoApplication.onCreate")
    }
}
