package screens

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import core.AppManager
import core.WebBaseConfig
import helpers.ModalHelper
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

    // Locators (Legacy Bank Mega Branch)
    public static final String TO_USERNAME   = 'Object Repository/Login/Page_Bank Mega Branch/01. TextField-Username'
    public static final String TO_PASSWORD   = 'Object Repository/Login/Page_Bank Mega Branch/01. TextField-Password'
    public static final String TO_BTN_LOGIN  = 'Object Repository/Login/Page_Bank Mega Branch/01. Button-Login'
    public static final String TO_DASHBOARD  = 'Object Repository/Login/Page_Bank Mega Branch/02. Page-Dashboard'
    public static final String TO_DASH_TITLE = 'Object Repository/Login/Page_Bank Mega Branch/02. Text-Dashboard-Nomor Referensi Transaksi'

    // Locators BDS HOST (Login_Normal / Page_BDS HOST)
    public static final String TO_BDS_HOST_NIP            = 'Object Repository/Login/Page_BDS HOST/00. Input - NIP'
    public static final String TO_BDS_HOST_PASSWORD       = 'Object Repository/Login/Page_BDS HOST/00. Input - Password'
    public static final String TO_BDS_HOST_BTN_MASUK      = 'Object Repository/Login/Page_BDS HOST/00. Button - MASUK'
    public static final String TO_BDS_HOST_MODAL_LOADING  = 'Object Repository/Login/Page_BDS HOST/00. Modal - Loading Please Wait'
    public static final String TO_BDS_HOST_MODAL_TITLE    = 'Object Repository/Login/Page_BDS HOST/00. Modal - Title Sign In'
    public static final String TO_BDS_HOST_MSG_SUCCESS    = 'Object Repository/Login/Page_BDS HOST/00. Modal - Login Successfully'
    public static final String TO_BDS_HOST_BTN_OK_SUCCESS = 'Object Repository/Login/Page_BDS HOST/00. Modal - Button OK Success'
    public static final String TO_BDS_HOST_MSG_INVALID    = 'Object Repository/Login/Page_BDS HOST/00. Modal - Invalid Password'
    public static final String TO_BDS_HOST_BTN_OK_ERROR   = 'Object Repository/Login/Page_BDS HOST/00. Modal - Button OK Error'
    public static final String TO_BDS_HOST_DASH_HEADER    = 'Object Repository/Dashboard/Page_BDS HOST/01. Header - BDS'
    public static final String TO_BDS_HOST_DASH_INQUIRY   = 'Object Repository/Dashboard/Page_BDS HOST/01. Menu - Inquiry'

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

    // BDS HOST Login Normal flow & validations (Object Repository/Login/Page_BDS HOST)

    /**
     * Memvalidasi elemen form halaman Login BDS HOST (Field NIP, Kata Kunci, dan Tombol MASUK).
     */
    @Keyword
    static boolean verifyBdsHostLoginForm(String screenshotDir = "", int stepNumber = 1) {
        TestObject objNip      = findTestObject(TO_BDS_HOST_NIP)
        TestObject objPassword = findTestObject(TO_BDS_HOST_PASSWORD)
        TestObject objBtnMasuk = findTestObject(TO_BDS_HOST_BTN_MASUK)

        boolean nipVisible  = VerificationHelper.verifyElementVisible(objNip, "Field Input NIP BDS HOST", 15)
        boolean passVisible = VerificationHelper.verifyElementVisible(objPassword, "Field Input Kata Kunci BDS HOST", 10)
        boolean btnVisible  = VerificationHelper.verifyElementVisible(objBtnMasuk, "Tombol MASUK BDS HOST", 10) &&
                              VerificationHelper.verifyTextEquals(objBtnMasuk, "MASUK", "Label Tombol Submit")

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, stepNumber, "Halaman Login BDS HOST Muncul")
        }

        return nipVisible && passVisible && btnVisible
    }

    /**
     * Mengisi kredensial NIP & Kata Kunci pada halaman Login BDS HOST lalu menekan tombol MASUK.
     */
    @Keyword
    static boolean submitBdsHostCredentials(String nip, String password, String screenshotDir = "") {
        def config = WebBaseConfig.getWebConfig()
        int timeout = (config.TIMEOUT_DURATION as Integer) ?: 30

        KeywordUtil.logInfo("🔑 Memulai submit Login BDS HOST dengan NIP: ${nip}")

        if (!verifyBdsHostLoginForm(screenshotDir, 1)) {
            return false
        }

        TestObject objNip      = findTestObject(TO_BDS_HOST_NIP)
        TestObject objPassword = findTestObject(TO_BDS_HOST_PASSWORD)
        TestObject objBtnMasuk = findTestObject(TO_BDS_HOST_BTN_MASUK)
        TestObject objLoading  = findTestObject(TO_BDS_HOST_MODAL_LOADING)

        // 1. Input & validasi NIP terisi sesuai input
        WebElementUtil.safeSetText(objNip, nip)
        String actualNip = WebUI.getAttribute(objNip, 'value', FailureHandling.OPTIONAL) ?: ""
        if (actualNip == nip) {
            KeywordUtil.logInfo("✅ [PASS] Field NIP terisi benar: '${actualNip}'")
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Nilai field NIP tidak sesuai! Expected: '${nip}', Actual: '${actualNip}'")
            return false
        }

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, 2, "Input NIP BDS HOST")
        }

        // 2. Input & validasi Kata Kunci terisi
        WebElementUtil.safeSetText(objPassword, password)
        String actualPass = WebUI.getAttribute(objPassword, 'value', FailureHandling.OPTIONAL) ?: ""
        if ((password?.isEmpty() && actualPass.isEmpty()) || (!password?.isEmpty() && !actualPass.isEmpty())) {
            KeywordUtil.logInfo("✅ [PASS] Field Kata Kunci berhasil diisi (masked).")
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Field Kata Kunci gagal diisi!")
            return false
        }

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, 3, "Input Kata Kunci BDS HOST")
        }

        // 3. Klik tombol MASUK & tunggu transisi modal Loading... Please Wait selesai
        WebElementUtil.safeClick(objBtnMasuk)
        WaitUtil.waitForElementNotPresent(objLoading, timeout)
        return true
    }

    /**
     * Eksekusi Positive Login BDS HOST menggunakan kredensial valid dari WebBaseConfig,
     * termasuk validasi pop-up 'Login Successfully' dan klik tombol OK.
     */
    @Keyword
    static boolean loginBdsHostValid(String screenshotDir = "") {
        def config = WebBaseConfig.getWebConfig()
        String nip = config.USERNAME_BDS_HOST.toString()
        String password = config.PASSWORD_BDS_HOST.toString()

        if (!submitBdsHostCredentials(nip, password, screenshotDir)) {
            return false
        }
        return verifyBdsHostLoginSuccessModal(screenshotDir, 4)
    }

    /**
     * Memvalidasi pop-up SweetAlert2 'Sign In' -> 'Login Successfully' lalu menekan tombol OK.
     */
    @Keyword
    static boolean verifyBdsHostLoginSuccessModal(String screenshotDir = "", int stepNumber = 4) {
        def config = WebBaseConfig.getWebConfig()
        int timeout = (config.TIMEOUT_DURATION as Integer) ?: 30

        TestObject objModalTitle = findTestObject(TO_BDS_HOST_MODAL_TITLE)
        TestObject objSuccessMsg = findTestObject(TO_BDS_HOST_MSG_SUCCESS)
        TestObject objInvalidMsg = findTestObject(TO_BDS_HOST_MSG_INVALID)
        TestObject objBtnOk      = findTestObject(TO_BDS_HOST_BTN_OK_SUCCESS)

        boolean msgVisible = VerificationHelper.verifyElementVisible(objSuccessMsg, "Pop-up 'Login Successfully'", timeout) &&
                             VerificationHelper.verifyTextEquals(objSuccessMsg, "Login Successfully", "Pesan Pop-up Login")
        boolean titleValid = VerificationHelper.verifyElementVisible(objModalTitle, "Judul Modal 'Sign In'", 10) &&
                             VerificationHelper.verifyTextEquals(objModalTitle, "Sign In", "Judul Modal")
        boolean noError    = VerificationHelper.verifyElementNotPresent(objInvalidMsg, "Pesan Error Invalid Password", 2)

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, stepNumber, "Pop-up Login Successfully")
        }

        boolean okClicked = ModalHelper.clickModalConfirmButton(objBtnOk, 10)
        WaitUtil.waitForElementNotPresent(objSuccessMsg, 10)

        if (msgVisible && titleValid && noError && okClicked) {
            KeywordUtil.logInfo("✅ [PASS] Validasi Pop-up Login Successfully & konfirmasi OK berhasil!")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Validasi Pop-up Login Successfully gagal!")
            return false
        }
    }

    /**
     * Eksekusi Negative Login BDS HOST sesuai 7 langkah standar:
     * 1. Buka web BDS & validasi halaman login - screenshot (01)
     * 2. Input NIP = UATSTAFF5
     * 3. Input Kata Kunci = Tes - screenshot (02)
     * 4. Klik MASUK
     * 5. Verify 'Loading... Please Wait' - screenshot (03)
     * 6. Verify 'INVALID PASSWORD/ENCRYPTION ALGORITHM' - screenshot (04)
     * 7. Close pop-up (dilanjutkan close browser pada Test Case)
     */
    @Keyword
    static boolean loginBdsHostInvalidPassword(
        String screenshotDir = "",
        String customNip = "",
        String customInvalidPassword = ""
    ) {
        def config = WebBaseConfig.getWebConfig()
        int timeout = (config.TIMEOUT_DURATION as Integer) ?: 30
        String nip = customNip?.trim() ? customNip : (config.USERNAME_BDS_HOST?.toString() ?: "UATSTAFF5")
        String invalidPassword = customInvalidPassword?.trim() ? customInvalidPassword : (config.PASSWORD_INVALID_BDS_HOST?.toString() ?: "Tes")

        TestObject objNip        = findTestObject(TO_BDS_HOST_NIP)
        TestObject objPassword   = findTestObject(TO_BDS_HOST_PASSWORD)
        TestObject objBtnMasuk   = findTestObject(TO_BDS_HOST_BTN_MASUK)
        TestObject objLoading    = findTestObject(TO_BDS_HOST_MODAL_LOADING)
        TestObject objInvalidMsg = findTestObject(TO_BDS_HOST_MSG_INVALID)
        TestObject objBtnOkError = findTestObject(TO_BDS_HOST_BTN_OK_ERROR)

        int screenshotStep = 1
        boolean formReady = VerificationHelper.verifyElementVisible(objNip, "Field Input NIP BDS HOST", 15) &&
                            VerificationHelper.verifyElementVisible(objPassword, "Field Input Kata Kunci BDS HOST", 10) &&
                            VerificationHelper.verifyElementVisible(objBtnMasuk, "Tombol MASUK BDS HOST", 10)
        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, screenshotStep++, "Buka Web BDS HOST")
        }
        if (!formReady) {
            return false
        }

        KeywordUtil.logInfo("🔑 Input NIP: ${nip}")
        if (!WebElementUtil.safeSetText(objNip, nip)) {
            return false
        }

        KeywordUtil.logInfo("🔑 Input Kata Kunci Invalid: ${invalidPassword}")
        if (!WebElementUtil.safeSetText(objPassword, invalidPassword)) {
            return false
        }
        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, screenshotStep++, "Input NIP dan Kata Kunci")
        }

        if (!WebElementUtil.safeClick(objBtnMasuk)) {
            return false
        }

        TestObject firstModal = WaitUtil.waitForAnyElement([objLoading, objInvalidMsg], timeout)
        if (firstModal != null && firstModal.getObjectId() == objLoading.getObjectId() && WebUI.verifyElementVisible(objLoading, FailureHandling.OPTIONAL)) {
            KeywordUtil.logInfo("ℹ️ [OPTIONAL] Pop-up 'Loading... Please Wait' tertangkap di layar.")
            if (screenshotDir) {
                ScreenshotHelper.takeStepScreenshot(screenshotDir, screenshotStep++, "Verify Loading Please Wait")
            }
        } else {
            KeywordUtil.logInfo("ℹ️ [OPTIONAL] Pop-up 'Loading... Please Wait' dilewati karena respons server cepat.")
        }

        boolean invalidVerified = VerificationHelper.verifyElementVisible(objInvalidMsg, "Pop-up 'INVALID PASSWORD/ENCRYPTION ALGORITHM'", timeout) &&
                                  VerificationHelper.verifyTextContains(objInvalidMsg, "INVALID PASSWORD/ENCRYPTION ALGORITHM", "Pesan Error Login")
        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, screenshotStep++, "Verify INVALID PASSWORD ENCRYPTION ALGORITHM")
        }

        ModalHelper.clickModalConfirmButton(objBtnOkError, 5)

        if (invalidVerified) {
            KeywordUtil.logInfo("✅ [PASS] Alur Negative Login BDS HOST tervalidasi lengkap!")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Validasi Negative Login BDS HOST gagal!")
            return false
        }
    }

    /**
     * Memvalidasi pop-up error Negative Login ('Sign In' -> 'INVALID PASSWORD/ENCRYPTION ALGORITHM'),
     * menutup pop-up dengan tombol OK, dan memastikan user tetap tertahan di halaman Login (tidak tembus Dashboard).
     */
    @Keyword
    static boolean verifyBdsHostLoginInvalidModal(
        String screenshotDir = "",
        String expectedErrorSubstring = "INVALID PASSWORD/ENCRYPTION ALGORITHM",
        int stepNumber = 4
    ) {
        def config = WebBaseConfig.getWebConfig()
        int timeout = (config.TIMEOUT_DURATION as Integer) ?: 30

        TestObject objModalTitle  = findTestObject(TO_BDS_HOST_MODAL_TITLE)
        TestObject objInvalidMsg  = findTestObject(TO_BDS_HOST_MSG_INVALID)
        TestObject objSuccessMsg  = findTestObject(TO_BDS_HOST_MSG_SUCCESS)
        TestObject objBtnOkError  = findTestObject(TO_BDS_HOST_BTN_OK_ERROR)
        TestObject objNip         = findTestObject(TO_BDS_HOST_NIP)
        TestObject objBtnMasuk    = findTestObject(TO_BDS_HOST_BTN_MASUK)
        TestObject objDashHeader  = findTestObject(TO_BDS_HOST_DASH_HEADER)
        TestObject objDashInquiry = findTestObject(TO_BDS_HOST_DASH_INQUIRY)

        // 1. Validasi pesan error SweetAlert2 muncul sesuai ekspektasi
        boolean errVisible = VerificationHelper.verifyElementVisible(objInvalidMsg, "Pop-up Error Login Invalid", timeout) &&
                             VerificationHelper.verifyTextContains(objInvalidMsg, expectedErrorSubstring, "Pesan Error Login")
        boolean titleValid = VerificationHelper.verifyElementVisible(objModalTitle, "Judul Modal 'Sign In'", 10) &&
                             VerificationHelper.verifyTextEquals(objModalTitle, "Sign In", "Judul Modal")
        boolean noSuccess  = VerificationHelper.verifyElementNotPresent(objSuccessMsg, "Pop-up Login Successfully", 2)

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, stepNumber, "Pop-up Error Invalid Password")
        }

        // 2. Klik tombol OK pada modal error & pastikan modal tertutup
        boolean okClicked = ModalHelper.clickModalConfirmButton(objBtnOkError, 10)
        WaitUtil.waitForElementNotPresent(objInvalidMsg, 10)

        // 3. Security Guard: pastikan user tetap di halaman Login & tidak masuk ke Dashboard BDS HOST
        boolean stayOnLogin = VerificationHelper.verifyElementVisible(objNip, "Field NIP (Tetap di Halaman Login)", 10) &&
                              VerificationHelper.verifyElementVisible(objBtnMasuk, "Tombol MASUK (Tetap di Halaman Login)", 5)
        boolean blockedDash = VerificationHelper.verifyElementNotPresent(objDashHeader, "Header Dashboard 'BDS'", 2) &&
                              VerificationHelper.verifyElementNotPresent(objDashInquiry, "Menu Sidebar 'Inquiry'", 2)

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, stepNumber + 1, "Validasi Tetap di Halaman Login")
        }

        if (errVisible && titleValid && noSuccess && okClicked && stayOnLogin && blockedDash) {
            KeywordUtil.logInfo("✅ [PASS] Negative Login BDS HOST tervalidasi: error muncul & akses Dashboard tertolak!")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Validasi Negative Login BDS HOST gagal!")
            return false
        }
    }
}
