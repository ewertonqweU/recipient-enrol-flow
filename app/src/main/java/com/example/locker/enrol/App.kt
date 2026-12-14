package com.example.locker.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("recipient-enrol-flow", "engine ready=$ok ($message)") }
    }
}
