package com.alikindoi.firebase.ailogic.di

import com.alikindoi.firebase.ailogic.data.bridge.NativeFirebaseAiClient
import com.alikindoi.firebase.ailogic.data.repository.FirebaseAiPromptRepository
import com.alikindoi.firebase.ailogic.domain.repository.AiPromptRepository
import com.alikindoi.firebase.ailogic.domain.usecase.RunPromptUseCase
import com.alikindoi.firebase.ailogic.presentation.FirebaseAiLogicViewModel
import org.koin.core.module.Module
import org.koin.dsl.module

fun appModule(nativeFirebaseAiClient: NativeFirebaseAiClient): Module = module {
    single<NativeFirebaseAiClient> { nativeFirebaseAiClient }
    single<AiPromptRepository> { FirebaseAiPromptRepository(get()) }
    factory { RunPromptUseCase(get()) }
    factory { FirebaseAiLogicViewModel(get()) }
}
