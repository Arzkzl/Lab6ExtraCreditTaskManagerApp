package com.example.lab6extracredittaskmanagerapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform