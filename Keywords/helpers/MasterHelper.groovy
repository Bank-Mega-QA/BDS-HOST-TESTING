package helpers

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import core.WebBaseConfig

/**
 * ===================================================================================================
 * 🎛️ MASTERHELPER — CENTRAL ORCHESTRATOR & SHORTCUT DISPATCHER
 * ===================================================================================================
 * Menyediakan shortcut dan orkestrasi umum untuk eksekusi Test Case WebUI BDS.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Helper Keyword
 * ===================================================================================================
 */
public class MasterHelper {

    /**
     * Melakukan jeda waktu aman sesuai konfigurasi runtime delay.
     */
    @Keyword
    static void sleepDefault() {
        int delay = (WebBaseConfig.getWebConfig().DELAY_DURATION as Integer) ?: 2
        WebUI.delay(delay)
    }

    /**
     * Log penanda langkah pengujian dengan format yang mudah dibaca di report console.
     */
    @Keyword
    static void logStep(int stepNumber, String description) {
        KeywordUtil.logInfo("==================================================")
        KeywordUtil.logInfo("📌 LANGKAH ${stepNumber}: ${description}")
        KeywordUtil.logInfo("==================================================")
    }
}
