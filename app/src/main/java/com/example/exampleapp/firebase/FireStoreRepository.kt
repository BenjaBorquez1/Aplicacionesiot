package com.example.exampleapp.firebase

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

data class UserData(val email: String, val device: String = "Arduino UNO R4 WiFi")

class FirestoreRepository {
    private val db = FirebaseFirestore.getInstance()

    suspend fun saveUser(email: String) {
        db.collection("users").document(email).set(UserData(email)).await()
    }
}
