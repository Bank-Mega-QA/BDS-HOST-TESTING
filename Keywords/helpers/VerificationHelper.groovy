package helpers

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import utils.WaitUtil
import utils.WebElementUtil
import utils.TextNormalizer

/**
 * ===================================================================================================
 * ✅ VERIFICATIONHELPER — ASSERTION & VALIDATION ENGINE FOR WEBUI
 * ===================================================================================================
 * Helper terpusat untuk verifikasi status elemen, kecocokan teks, nilai atribut, dan URL.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Helper Keyword
 * ===================================================================================================
 */
public class VerificationHelper {

    /**
     * Memverifikasi apakah sebuah elemen muncul di layar (visible).
     */
    @Keyword
    static boolean verifyElementVisible(TestObject to, String elementName = "Elemen Web", int timeout = 10) {
        boolean isVisible = WaitUtil.waitForElementVisible(to, timeout)
        if (isVisible) {
            KeywordUtil.logInfo("✅ [PASS] ${elementName} terlihat di layar.")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] ${elementName} TIDAK terlihat dalam ${timeout} detik!")
            return false
        }
    }

    /**
     * Memverifikasi bahwa sebuah elemen TIDAK muncul di DOM (misal: guard halaman dashboard pada negative login).
     */
    @Keyword
    static boolean verifyElementNotPresent(TestObject to, String elementName = "Elemen Web", int timeout = 3) {
        boolean notPresent = WaitUtil.waitForElementNotPresent(to, timeout)
        if (notPresent) {
            KeywordUtil.logInfo("✅ [PASS] ${elementName} dipastikan tidak muncul di layar.")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] ${elementName} SEHARUSNYA TIDAK MUNCUL, tetapi terdeteksi di layar!")
            return false
        }
    }

    /**
     * Memverifikasi teks pada elemen sesuai persis dengan expected text.
     */
    @Keyword
    static boolean verifyTextEquals(TestObject to, String expectedText, String fieldName = "Field") {
        String actualText = WebElementUtil.safeGetText(to)
        String cleanActual = TextNormalizer.cleanWhitespace(actualText)
        String cleanExpected = TextNormalizer.cleanWhitespace(expectedText)

        if (cleanActual.equals(cleanExpected)) {
            KeywordUtil.logInfo("✅ [PASS] Teks ${fieldName} sesuai: '${cleanActual}'")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Teks ${fieldName} tidak cocok! Expected: '${cleanExpected}', Actual: '${cleanActual}'")
            return false
        }
    }

    /**
     * Memverifikasi teks pada elemen mengandung substring tertentu (contains ignore case).
     */
    @Keyword
    static boolean verifyTextContains(TestObject to, String expectedSubstring, String fieldName = "Field") {
        String actualText = WebElementUtil.safeGetText(to)
        if (TextNormalizer.containsIgnoreCase(actualText, expectedSubstring)) {
            KeywordUtil.logInfo("✅ [PASS] Teks ${fieldName} '${actualText}' mengandung '${expectedSubstring}'")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Teks ${fieldName} '${actualText}' TIDAK mengandung '${expectedSubstring}'")
            return false
        }
    }

    /**
     * Memverifikasi URL browser saat ini mengandung teks tertentu.
     */
    @Keyword
    static boolean verifyUrlContains(String urlSubstring, int timeout = 10) {
        try {
            boolean matches = WebUI.verifyMatch(WebUI.getUrl(), ".*${urlSubstring}.*", true, FailureHandling.OPTIONAL)
            if (matches) {
                KeywordUtil.logInfo("✅ [PASS] URL saat ini mengandung '${urlSubstring}'")
                return true
            }
        } catch (Exception ignored) {}

        KeywordUtil.markFailed("❌ [FAIL] URL saat ini '${WebUI.getUrl()}' TIDAK mengandung '${urlSubstring}'")
        return false
    }
}
