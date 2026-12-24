package org.example.project.dependencies

interface AuthRepository {
    suspend fun testKtor(p1: String): String
}