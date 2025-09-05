package com.example.microfinanciera.core.security

import org.junit.Assert.*
import org.junit.Test

class SessionManagerTest {

    @Test
    fun `nuevo manager no esta logueado`() {
        val sm = SessionManager()
        assertFalse(sm.isLoggedIn())
        assertNull(sm.currentToken())
    }

    @Test
    fun `guardar token actualiza estado`() {
        val sm = SessionManager()
        sm.saveToken("abc123")
        assertTrue(sm.isLoggedIn())
        assertEquals("abc123", sm.currentToken())
    }

    @Test
    fun `clear limpia token y estado`() {
        val sm = SessionManager()
        sm.saveToken("tkn")
        sm.clear()
        assertFalse(sm.isLoggedIn())
        assertNull(sm.currentToken())
    }
}

