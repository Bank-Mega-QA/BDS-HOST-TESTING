package utils

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

/**
 * ===================================================================================================
 * 🛡️ FALLBACKHANDLER — AUTOMATED RETRY & RECOVERY MECHANISM
 * ===================================================================================================
 * Menangani retry otomatis pada aksi yang rentan terhadap network latency atau stale DOM elements.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Utility Engine
 * ===================================================================================================
 */
public class FallbackHandler {

    /**
     * Menjalankan sebuah closure aksi dengan mekanisme retry hingga batas maksimal percobaan.
     *
     * @param maxAttempts Jumlah maksimal percobaan (default: 3)
     * @param delaySeconds Waktu tunggu antar percobaan (default: 2 detik)
     * @param actionName Nama aksi untuk keperluan logging
     * @param action Closure/blok kode yang akan dieksekusi
     * @return Nilai kembalian dari action jika berhasil, atau null jika gagal setelah seluruh retry
     */
    @Keyword
    static Object executeWithRetry(int maxAttempts = 3, int delaySeconds = 2, String actionName = "Aksi WebUI", Closure action) {
        int attempt = 0
        Exception lastException = null

        while (attempt < maxAttempts) {
            attempt++
            try {
                KeywordUtil.logInfo("🔄 Menjalankan '${actionName}' (Percobaan ${attempt}/${maxAttempts})...")
                Object result = action.call()
                return result
            } catch (Exception e) {
                lastException = e
                KeywordUtil.markWarning("⚠️ Percobaan ${attempt} gagal untuk '${actionName}': ${e.message}")
                if (attempt < maxAttempts) {
                    WebUI.delay(delaySeconds)
                }
            }
        }

        KeywordUtil.markFailed("❌ Gagal mengeksekusi '${actionName}' setelah ${maxAttempts} percobaan: ${lastException?.message}")
        return null
    }
}
