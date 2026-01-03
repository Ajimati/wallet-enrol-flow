package com.example.wallet.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("wallet-enrol-flow", "engine ready=$ok ($message)") }
    }
}
