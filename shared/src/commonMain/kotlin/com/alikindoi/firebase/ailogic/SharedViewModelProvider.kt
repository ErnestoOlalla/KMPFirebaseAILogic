package com.alikindoi.firebase.ailogic

import com.alikindoi.firebase.ailogic.presentation.FirebaseAiLogicViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.get

class ViewModelProvider : KoinComponent {
    fun getFirebaseAiLogicViewModel(): FirebaseAiLogicViewModel = get()
}
