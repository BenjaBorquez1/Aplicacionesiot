package com.example.exampleapp.firebase

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    suspend fun login(email: String, password: String): Boolean =
        try {
            auth.signInWithEmailAndPassword(email, password).await()
            Log.d("AuthRepository", "Inicio de sesión exitoso: $email")
            true
        } catch (e: Exception) {
            Log.e("AuthRepository", "Error en login: ${e.message}", e)
            false
        }

    suspend fun register(email: String, password: String): Boolean =
        try {
            auth.createUserWithEmailAndPassword(email, password).await()
            Log.d("AuthRepository", "Registro exitoso: $email")
            true
        } catch (e: Exception) {
            Log.e("AuthRepository", "Error en registro: ${e.message}", e)
            false
        }

    fun logout() = auth.signOut()

    fun currentUser() = auth.currentUser
}
