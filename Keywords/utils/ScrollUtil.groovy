package utils

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebDriver

/**
 * ===================================================================================================
 * 📜 SCROLLUTIL — WEB SCROLLING & POSITIONING UTILITIES
 * ===================================================================================================
 * Menyediakan fungsi scroll halaman browser secara dinamis via Selenium dan JavaScript Executor.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Utility Engine
 * ===================================================================================================
 */
public class ScrollUtil {

    /**
     * Melakukan scroll sampai elemen terlihat di viewport browser.
     */
    @Keyword
    static void scrollToElement(TestObject to) {
        if (to == null) return
        try {
            WebUI.scrollToElement(to, 5, FailureHandling.OPTIONAL)
        } catch (Exception ignored) {}
    }

    /**
     * Scroll ke paling bawah halaman web (Bottom of Page).
     */
    @Keyword
    static void scrollToBottom() {
        try {
            WebDriver driver = DriverFactory.getWebDriver()
            JavascriptExecutor js = (JavascriptExecutor) driver
            js.executeScript("window.scrollTo({top: document.body.scrollHeight, behavior: 'smooth'});")
            WebUI.delay(1)
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ scrollToBottom failed: ${e.message}")
        }
    }

    /**
     * Scroll ke paling atas halaman web (Top of Page).
     */
    @Keyword
    static void scrollToTop() {
        try {
            WebDriver driver = DriverFactory.getWebDriver()
            JavascriptExecutor js = (JavascriptExecutor) driver
            js.executeScript("window.scrollTo({top: 0, behavior: 'smooth'});")
            WebUI.delay(1)
        } catch (Exception e) {
            KeywordUtil.logInfo("⚠️ scrollToTop failed: ${e.message}")
        }
    }

    /**
     * Scroll layar sebesar piksel vertikal tertentu.
     */
    @Keyword
    static void scrollByPixels(int yOffset) {
        try {
            WebDriver driver = DriverFactory.getWebDriver()
            JavascriptExecutor js = (JavascriptExecutor) driver
            js.executeScript("window.scrollBy(0, ${yOffset});")
        } catch (Exception ignored) {}
    }
}
