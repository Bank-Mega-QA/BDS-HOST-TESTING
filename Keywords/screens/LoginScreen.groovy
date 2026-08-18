package screens

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import core.AppManager
import core.WebBaseConfig
import helpers.ScreenshotHelper
import helpers.VerificationHelper
import utils.WaitUtil
import utils.WebElementUtil

/**
 * ===================================================================================================
 * 🔐 LOGINSCREEN — BDS LOGIN PAGE OBJECT MODEL
 * ===================================================================================================
 * Page Object Model untuk menangani seluruh interaksi pada halaman Login BDS Bank Mega.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Screen / Page Object
 * ===================================================================================================
 */
public class LoginScreen {

    // Locators
    public static final String TO_USERNAME   = 'Object Repository/Login/Page_Bank Mega Branch/01. TextField-Username'
    public static final String TO_PASSWORD   = 'Object Repository/Login/Page_Bank Mega Branch/01. TextField-Password'
    public static final String TO_BTN_LOGIN  = 'Object Repository/Login/Page_Bank Mega Branch/01. Button-Login'
    public static final String TO_DASHBOARD  = 'Object Repository/Login/Page_Bank Mega Branch/02. Page-Dashboard'
    public static final String TO_DASH_TITLE = 'Object Repository/Login/Page_Bank Mega Branch/02. Text-Dashboard-Nomor Referensi Transaksi'

    /**
     * Melakukan full login flow menggunakan kredensial Staff.
     */
    @Keyword
    static boolean loginAsStaff(String screenshotDir = "") {
        def config = WebBaseConfig.getWebConfig()
        return performLogin(config.USERNAME_STAFF.toString(), config.PASSWORD_STAFF.toString(), screenshotDir)
    }

    /**
     * Melakukan full login flow menggunakan kredensial SPV (Supervisor).
     */
    @Keyword
    static boolean loginAsSPV(String screenshotDir = "") {
        def config = WebBaseConfig.getWebConfig()
        return performLogin(config.USERNAME_SPV.toString(), config.PASSWORD_SPV.toString(), screenshotDir)
    }

    /**
     * Melakukan login dengan kredensial kustom (positif / negatif scenario).
     */
    @Keyword
    static boolean performLogin(String username, String password, String screenshotDir = "") {
        KeywordUtil.logInfo("🔑 Memulai proses login BDS dengan user: ${username}")

        TestObject objUsername = findTestObject(TO_USERNAME)
        TestObject objPassword = findTestObject(TO_PASSWORD)
        TestObject objBtnLogin = findTestObject(TO_BTN_LOGIN)

        // Tunggu form login muncul
        WaitUtil.waitForElementVisible(objUsername, 15)

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, 1, "Halaman Login Muncul")
        }

        // Input Username
        WebElementUtil.safeSetText(objUsername, username)

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, 2, "Input Username")
        }

        // Input Password
        WebElementUtil.safeSetText(objPassword, password)

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, 3, "Input Password")
        }

        // Klik Login
        WebElementUtil.safeClick(objBtnLogin)

        return verifyLoginSuccess(screenshotDir)
    }

    /**
     * Memverifikasi apakah login berhasil dan halaman dashboard berhasil dimuat.
     */
    @Keyword
    static boolean verifyLoginSuccess(String screenshotDir = "") {
        def config = WebBaseConfig.getWebConfig()
        int timeout = (config.TIMEOUT_DURATION as Integer) ?: 30

        TestObject objDashboard = findTestObject(TO_DASHBOARD)
        TestObject objDashTitle = findTestObject(TO_DASH_TITLE)

        boolean isLoaded = WaitUtil.waitForElementPresent(objDashboard, timeout) || 
                           WaitUtil.waitForElementPresent(objDashTitle, timeout)

        if (isLoaded) {
            KeywordUtil.logInfo("✅ [PASS] Berhasil masuk ke Dashboard BDS!")
            if (screenshotDir) {
                ScreenshotHelper.takeStepScreenshot(screenshotDir, 4, "Dashboard Berhasil Dimuat")
            }
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Gagal memuat Dashboard BDS setelah login!")
            return false
        }
    }
}
