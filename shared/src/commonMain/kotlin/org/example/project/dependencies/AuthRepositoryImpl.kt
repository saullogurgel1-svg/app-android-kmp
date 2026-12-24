package org.example.project.dependencies

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.example.project.ktor.getKtorLogs
import org.example.project.models.CensorWords

class AuthRepositoryImpl(val client: HttpClient): AuthRepository {
    override suspend fun testKtor(p1: String): String {
        try {
            val response = client.get("http://www.purgomalum.com/service/json") {
                parameter("text", p1)
                contentType(ContentType.Application.Json)
            }
            val body = response.body<CensorWords>()
            return body.result
        }
        catch(e: Exception) {
            getKtorLogs(e.message!!)
            return "Fail"
        }
    }
}