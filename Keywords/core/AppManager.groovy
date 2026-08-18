package core

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebDriver

/**
 * ===================================================================================================
 * 🌐 APPMANAGER — BROWSER & SESSION LIFECYCLE CONTROLLER
 * ===================================================================================================
 * Mengontrol daur hidup browser WebUI: open, navigate, maximize, clean cookies, switch tab, dan close.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Core Engine
 * ===================================================================================================
 */
public class AppManager {

    /**
     * Membuka browser, memaksimalkan layar, dan mengarahkan langsung ke base URL BDS.
     *
     * @param customUrl (Opsional) URL kustom jika ingin membuka halaman selain Base URL.
     */
    @Keyword
    static void openBrowserAndNavigate(String customUrl = "") {
        def config = WebBaseConfig.getWebConfig()
        String targetUrl = customUrl?.trim() ? customUrl : config.WEB_URL

        KeywordUtil.logInfo("🚀 Membuka Browser WebUI...")
        WebUI.openBrowser('')
        WebUI.maximizeWindow()

        if (targetUrl) {
            KeywordUtil.logInfo("🌐 Navigasi ke URL: ${targetUrl}")
            WebUI.navigateToUrl(targetUrl)
        } else {
            KeywordUtil.markWarning("⚠️ Base URL belum diset di konfigurasi / GlobalVariable.")
        }
    }

    /**
     * Navigasi ke URL yang ada di konfigurasi WebBaseConfig.
     */
    @Keyword
    static void navigateURL(String customUrl = "") {
        def config = WebBaseConfig.getWebConfig()
        String targetUrl = customUrl?.trim() ? customUrl : config.WEB_URL

        if (targetUrl) {
            KeywordUtil.logInfo("🌐 Navigasi ke URL: ${targetUrl}")
            WebUI.navigateToUrl(targetUrl)
        } else {
            KeywordUtil.markWarning("⚠️ Target URL kosong.")
        }
    }

    /**
     * Refresh halaman browser saat ini.
     */
    @Keyword
    static void refreshPage() {
        KeywordUtil.logInfo("🔄 Me-refresh halaman browser...")
        WebUI.refresh()
    }

    /**
     * Menghapus seluruh cookies browser untuk reset session.
     */
    @Keyword
    static void clearSession() {
        try {
            KeywordUtil.logInfo("🧹 Menghapus seluruh cookies session...")
            WebUI.deleteAllCookies()
        } catch (Exception e) {
            KeywordUtil.markWarning("⚠️ Gagal menghapus cookies: ${e.message}")
        }
    }

    /**
     * Menutup browser secara aman.
     */
    @Keyword
    static void closeBrowser() {
        try {
            KeywordUtil.logInfo("🛑 Menutup browser...")
            WebUI.closeBrowser()
        } catch (Exception e) {
            KeywordUtil.markWarning("⚠️ Gagal menutup browser: ${e.message}")
        }
    }

    /**
     * Mengambil WebDriver aktif saat ini.
     */
    static WebDriver getDriver() {
        return DriverFactory.getWebDriver()
    }
}
