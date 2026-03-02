package com.blackmagic.blackmagicrecipe

sealed class LoginUiEvent {
    data object LoginSuccessEvent : LoginUiEvent()
}