package com.example.uieventsuistates

import com.example.uieventsuistates.myApp.AuthViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { AuthViewModel() }
}