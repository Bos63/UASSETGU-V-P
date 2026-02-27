package com.uassetgui.app.auth

data class KeyAuthResult(val success: Boolean, val message: String)

class KeyAuthService {
    /**
     * Production'da panel.com.tr üzerindeki endpoint'e HTTP POST yapılmalıdır.
     */
    fun verifyKey(key: String): KeyAuthResult {
        if (key.length < 8) {
            return KeyAuthResult(false, "Geçersiz key formatı")
        }

        // TODO: real HTTP verification and secure token persistence
        return KeyAuthResult(true, "Giriş başarılı")
    }
}
