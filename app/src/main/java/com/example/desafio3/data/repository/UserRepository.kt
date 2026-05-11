package com.example.desafio3.data.repository

import com.example.desafio3.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class UserRepository {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    suspend fun registerUser(user: User, pass: String): Result<User> {
        return try {
            val result = auth.createUserWithEmailAndPassword(user.correo, pass).await()
            val userId = result.user?.uid ?: throw Exception("Error al obtener UID")
            val newUser = user.copy(id = userId)
            db.collection("users").document(userId).set(newUser).await()
            Result.success(newUser)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun loginUser(email: String, pass: String): Result<User> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, pass).await()
            val userId = result.user?.uid ?: throw Exception("Error al obtener UID")
            val userDoc = db.collection("users").document(userId).get().await()
            val user = userDoc.toObject(User::class.java) ?: throw Exception("Usuario no encontrado")
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getCurrentUser(): User? {
        // En una implementación real se podría persistir en SharedPreferences o DataStore
        // Por simplicidad en este ejemplo, se recupera del estado global o se consulta a Firestore si es necesario.
        return null 
    }

    fun logout() {
        auth.signOut()
    }
}
