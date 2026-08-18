package utils

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.Select

/**
 * ===================================================================================================
 * 🖱️ WEBELEMENTUTIL — SAFE WEB INTERACTIONS & JAVASCRIPT BRIDGES
 * ===================================================================================================
 * Menyediakan interaksi elemen Web yang tangguh terhadap overlay, stale elements, dan iframe.
 *
 * 🎯 Fitur:
 * 1. Safe Click & Safe SetText dengan auto-scroll into view dan fallback JS.
 * 2. Visual element highlight untuk debugging/screenshot.
 * 3. Dropdown handler (Select by Value, Label, Index).
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Utility Engine
 * ===================================================================================================
 */
public class WebElementUtil {

    /**
     * Melakukan klik pada TestObject secara aman:
     * Menunggu clickable -> scroll into view -> click -> fallback ke JavaScript click jika terhalang.
     */
    @Keyword
    static boolean safeClick(TestObject to, int timeout = 10) {
        if (to == null) {
            KeywordUtil.markFailed("❌ TestObject bernilai null!")
            return false
        }

        try {
            WaitUtil.waitForElementClickable(to, timeout)
            WebUI.scrollToElement(to, 2, FailureHandling.OPTIONAL)
            WebUI.click(to, FailureHandling.STOP_ON_FAILURE)
            return true
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ Standard click gagal, mencoba via JavaScript Click...")
            return jsClick(to)
        }
    }

    /**
     * Melakukan input teks secara aman setelah memastikan field terlihat dan bersih.
     */
    @Keyword
    static boolean safeSetText(TestObject to, String text, int timeout = 10) {
        if (to == null) {
            KeywordUtil.markFailed("❌ TestObject bernilai null!")
            return false
        }

        try {
            WaitUtil.waitForElementVisible(to, timeout)
            WebUI.scrollToElement(to, 2, FailureHandling.OPTIONAL)
            WebUI.clearText(to, FailureHandling.OPTIONAL)
            WebUI.setText(to, text, FailureHandling.STOP_ON_FAILURE)
            return true
        } catch (Exception e) {
            KeywordUtil.markFailed("❌ Gagal setText pada elemen ${to.getObjectId()}: ${e.message}")
            return false
        }
    }

    /**
     * Melakukan klik elemen langsung melalui eksekusi JavaScript (DOM).
     */
    @Keyword
    static boolean jsClick(TestObject to) {
        try {
            WebElement element = WebUiCommonHelper.findWebElement(to, 10)
            WebDriver driver = DriverFactory.getWebDriver()
            JavascriptExecutor js = (JavascriptExecutor) driver
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element)
            js.executeScript("arguments[0].click();", element)
            KeywordUtil.logInfo("✅ Berhasil JavaScript Click pada: ${to.getObjectId()}")
            return true
        } catch (Exception e) {
            KeywordUtil.markFailed("❌ JavaScript Click gagal pada ${to.getObjectId()}: ${e.message}")
            return false
        }
    }

    /**
     * Memberikan efek highlight border merah pada elemen web (cocok sebelum ambil screenshot).
     */
    @Keyword
    static void highlightElement(TestObject to) {
        try {
            WebElement element = WebUiCommonHelper.findWebElement(to, 5)
            WebDriver driver = DriverFactory.getWebDriver()
            JavascriptExecutor js = (JavascriptExecutor) driver
            js.executeScript("arguments[0].style.border='3px solid red';", element)
        } catch (Exception ignored) {}
    }

    /**
     * Memilih opsi dropdown HTML `<select>` berdasarkan teks yang tampak (Visible Text).
     */
    @Keyword
    static boolean selectDropdownByLabel(TestObject to, String label) {
        try {
            WaitUtil.waitForElementVisible(to, 10)
            WebUI.selectOptionByLabel(to, label, false, FailureHandling.STOP_ON_FAILURE)
            return true
        } catch (Exception e) {
            KeywordUtil.markFailed("❌ Gagal memilih dropdown label '${label}': ${e.message}")
            return false
        }
    }

    /**
     * Memilih opsi dropdown HTML `<select>` berdasarkan atribut value.
     */
    @Keyword
    static boolean selectDropdownByValue(TestObject to, String value) {
        try {
            WaitUtil.waitForElementVisible(to, 10)
            WebUI.selectOptionByValue(to, value, false, FailureHandling.STOP_ON_FAILURE)
            return true
        } catch (Exception e) {
            KeywordUtil.markFailed("❌ Gagal memilih dropdown value '${value}': ${e.message}")
            return false
        }
    }

    /**
     * Mengambil teks dari sebuah elemen secara aman.
     */
    @Keyword
    static String safeGetText(TestObject to, int timeout = 10) {
        if (to == null) return ""
        try {
            WaitUtil.waitForElementVisible(to, timeout)
            return WebUI.getText(to, FailureHandling.OPTIONAL)?.trim() ?: ""
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ Gagal getText: ${e.message}")
            return ""
        }
    }
}
