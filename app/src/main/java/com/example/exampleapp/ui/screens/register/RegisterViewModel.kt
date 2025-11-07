package com.example.exampleapp.ui.screens.register

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.exampleapp.firebase.AuthRepository
import com.example.exampleapp.firebase.FirestoreRepository
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {
    private val auth = AuthRepository()
    private val db = FirestoreRepository()

    fun register(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            try {
                val ok = auth.register(email, password)
                if (ok) {
                    db.saveUser(email)
                    onResult(true, null)
                } else {
                    onResult(false, "No se pudo registrar. Revisa el formato del correo o la contraseña.")
                }
            } catch (e: Exception) {
                Log.e("RegisterViewModel", "Error en registro: ${e.message}")
                onResult(false, e.message)
            }
        }
    }
}

