package com.alikindoi.firebase.ailogic

import com.alikindoi.firebase.ailogic.data.bridge.NativeFirebaseAiClient
import com.alikindoi.firebase.ailogic.di.appModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin

object SharedApp {
    fun start(service: NativeFirebaseAiClient) {
        service.initFirebaseAiLogic()
        stopKoin()
        startKoin {
            modules(appModule(service))
        }
    }
}
