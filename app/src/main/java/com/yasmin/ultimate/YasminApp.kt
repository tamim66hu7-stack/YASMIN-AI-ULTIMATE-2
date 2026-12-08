package com.yasmin.ultimate

import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory

class YasminApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
        FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
            DebugAppCheckProviderFactory.getInstance()
        )
        FirebaseAppCheck.getInstance().getAppCheckToken(false)
            .addOnSuccessListener {
                Log.d("YasminAppCheck", "App Check token request succeeded")
            }
            .addOnFailureListener { error ->
                Log.e("YasminAppCheck", "App Check token request failed", error)
            }
    }
}
