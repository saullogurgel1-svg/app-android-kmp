package org.example.project.ktor

import android.util.Log

actual fun getKtorLogs(m: String) {
    Log.e("KtorLogs", m)
}