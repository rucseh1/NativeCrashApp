package com.example.backtracecrashdemo

import android.app.Application
import backtraceio.library.BacktraceClient
import backtraceio.library.BacktraceCredentials

class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()

        val credentials = BacktraceCredentials(
            "https://submit.backtrace.io/ankursehgal/1f91e086e51a8c18c19a1435e8e76aaaf8101ea65c60c1654cf87c497d63be2f/json",
            ""
        )

        //val client = BacktraceClient(this, credentials)
        //client.enableNativeIntegration()
        val client = BacktraceClient(this, credentials)
        client.enableNativeIntegration()
        //val client = BacktraceClient.builder(this, credentials)
        //    .enableNativeIntegration()
        //    .build()
        client.send("App started")
    }
}