package com.iessanalberto.dam2.loginv1.states

data class MenuState(
    val nombre: String = "",
    val apellidos: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String = ""
)
