package com.example.shine_apps

object UserRepository {
    private val users = mutableMapOf<String, String>()

    init {
        // Pre-register a default user
        users["user@gmail.com"] = "1234"
    }

    fun registerUser(email: String, pass: String): Boolean {
        if (users.containsKey(email)) return false
        users[email] = pass
        return true
    }

    fun loginUser(email: String, pass: String): Boolean {
        return users[email] == pass
    }
}
