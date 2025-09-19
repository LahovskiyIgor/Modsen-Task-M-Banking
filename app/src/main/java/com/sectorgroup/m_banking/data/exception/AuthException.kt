package com.sectorgroup.m_banking.data.exception

sealed class AuthException(message: String) : Exception(message) {
    data object InvalidCredentials : AuthException("Invalid credentials")
    data object UserNotFound : AuthException("Such user not found")
}