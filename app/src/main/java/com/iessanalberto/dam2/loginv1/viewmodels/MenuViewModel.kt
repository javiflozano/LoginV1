package com.iessanalberto.dam2.loginv1.viewmodels


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.iessanalberto.dam2.loginv1.models.Persona

import com.iessanalberto.dam2.loginv1.states.MenuState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class MenuViewModel: ViewModel() {
    private val _menuState = MutableStateFlow(MenuState())
    val menuState: StateFlow<MenuState> = _menuState.asStateFlow()

    val db = Firebase.firestore

    // Métodos para cambiar los valores del MainState
    fun onNombreChanged(nombre: String){
        _menuState.update { it.copy(nombre = nombre) }
    }

    fun buscar(){
        _menuState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            var persona: Persona = Persona()
            val documents = db.collection("Alumnos")
                .whereEqualTo("nombre", _menuState.value.nombre)
                .get()
                .await()

            for (document in documents){
                persona = document.toObject(Persona::class.java)
            }
            _menuState.update { it.copy(
                isLoading = false,
                apellidos = persona.apellidos
            ) }


        }


    }
}