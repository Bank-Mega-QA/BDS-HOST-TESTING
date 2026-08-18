package utils

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import core.WebBaseConfig

/**
 * ===================================================================================================
 * ⏱️ WAITUTIL — SMART DYNAMIC WAIT & POLLING UTILITY FOR WEBUI
 * ===================================================================================================
 * Menggantikan hardcoded delay dengan dynamic polling berbasis status elemen WebUI.
 *
 * 🎯 Fitur:
 * 1. Explicit wait untuk visibility, clickability, presence, dan disappearance.
 * 2. Timeout terpusat dari WebBaseConfig.
 * 3. Polling loop dengan early exit untuk performa test suite maksimal.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Utility Engine
 * ===================================================================================================
 */
public class WaitUtil {

    private static int resolveTimeout(int customTimeout) {
        if (customTimeout > 0) {
            return customTimeout
        }
        return (WebBaseConfig.getWebConfig().TIMEOUT_DURATION as Integer) ?: 30
    }

    /**
     * Menunggu elemen terlihat (visible) di layar.
     */
    @Keyword
    static boolean waitForElementVisible(TestObject to, int timeout = 0) {
        if (to == null) return false
        int safeTimeout = resolveTimeout(timeout)
        try {
            return WebUI.waitForElementVisible(to, safeTimeout, FailureHandling.OPTIONAL)
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ waitForElementVisible failed: ${e.message}")
            return false
        }
    }

    /**
     * Menunggu elemen dapat diklik (clickable).
     */
    @Keyword
    static boolean waitForElementClickable(TestObject to, int timeout = 0) {
        if (to == null) return false
        int safeTimeout = resolveTimeout(timeout)
        try {
            return WebUI.waitForElementClickable(to, safeTimeout, FailureHandling.OPTIONAL)
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ waitForElementClickable failed: ${e.message}")
            return false
        }
    }

    /**
     * Menunggu elemen hadir di DOM (present).
     */
    @Keyword
    static boolean waitForElementPresent(TestObject to, int timeout = 0) {
        if (to == null) return false
        int safeTimeout = resolveTimeout(timeout)
        try {
            return WebUI.waitForElementPresent(to, safeTimeout, FailureHandling.OPTIONAL)
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ waitForElementPresent failed: ${e.message}")
            return false
        }
    }

    /**
     * Menunggu elemen hilang dari layar (misal: spinner loading / overlay).
     */
    @Keyword
    static boolean waitForElementNotPresent(TestObject to, int timeout = 0) {
        if (to == null) return true
        int safeTimeout = resolveTimeout(timeout)
        try {
            return WebUI.waitForElementNotPresent(to, safeTimeout, FailureHandling.OPTIONAL)
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ waitForElementNotPresent failed: ${e.message}")
            return false
        }
    }

    /**
     * Menunggu salah satu dari beberapa elemen muncul (multi-anchor polling).
     * Sangat berguna saat halaman bisa mengembalikan State Sukses atau State Error dialog.
     *
     * @param objects List TestObject yang ditunggu
     * @param timeout Waktu maksimal menunggu
     * @return TestObject yang pertama kali terdeteksi, atau null jika semua timeout
     */
    @Keyword
    static TestObject waitForAnyElement(List<TestObject> objects, int timeout = 0) {
        if (!objects) return null
        int safeTimeout = resolveTimeout(timeout)
        long endTime = System.currentTimeMillis() + (safeTimeout * 1000L)

        while (System.currentTimeMillis() < endTime) {
            for (TestObject to : objects) {
                if (to != null && WebUI.verifyElementPresent(to, 1, FailureHandling.OPTIONAL)) {
                    KeywordUtil.logInfo("🎯 Elemen terdeteksi: ${to.getObjectId()}")
                    return to
                }
            }
            WebUI.delay(1)
        }
        return null
    }

    /**
     * Menunggu halaman selesai loading (Page Load).
     */
    @Keyword
    static void waitForPageLoad(int timeout = 0) {
        int safeTimeout = resolveTimeout(timeout)
        try {
            WebUI.waitForPageLoad(safeTimeout, FailureHandling.OPTIONAL)
        } catch (Exception ignored) {}
    }
}
