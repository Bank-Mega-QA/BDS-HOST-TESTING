package screens

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import core.WebBaseConfig
import helpers.ScreenshotHelper
import helpers.VerificationHelper
import utils.WaitUtil
import utils.WebElementUtil

/**
 * ===================================================================================================
 * 📊 DASHBOARDSCREEN — BDS DASHBOARD PAGE OBJECT MODEL
 * ===================================================================================================
 * Page Object Model untuk validasi halaman utama Dashboard, menu navigasi, dan informasi transaksi.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Screen / Page Object
 * ===================================================================================================
 */
public class DashboardScreen {

    public static final String TO_DASHBOARD_CONTAINER = 'Object Repository/Login/Page_Bank Mega Branch/02. Page-Dashboard'
    public static final String TO_TEXT_NO_REFERENSI   = 'Object Repository/Login/Page_Bank Mega Branch/02. Text-Dashboard-Nomor Referensi Transaksi'

    // Locators BDS HOST (Login_Normal / Page_BDS HOST)
    public static final String TO_BDS_HOST_HEADER     = 'Object Repository/Dashboard/Page_BDS HOST/01. Header - BDS'
    public static final String TO_BDS_HOST_INQUIRY    = 'Object Repository/Dashboard/Page_BDS HOST/01. Menu - Inquiry'
    public static final String TO_BDS_HOST_PENGKINIAN = 'Object Repository/Dashboard/Page_BDS HOST/01. Menu - Pengkinian Rekening'
    public static final String TO_BDS_HOST_MONITORING = 'Object Repository/Dashboard/Page_BDS HOST/01. Menu - Monitoring Pengkinian Rekening'
    public static final String TO_BDS_HOST_LAPORAN    = 'Object Repository/Dashboard/Page_BDS HOST/01. Menu - Laporan Pengkinian Rekening'
    public static final String TO_BDS_HOST_LOGIN_NIP  = 'Object Repository/Login/Page_BDS HOST/00. Input - NIP'

    /**
     * Memverifikasi apakah elemen dashboard dan judul nomor referensi transaksi tampil.
     */
    @Keyword
    static boolean isDashboardLoaded(int timeout = 15) {
        TestObject objContainer = findTestObject(TO_DASHBOARD_CONTAINER)
        TestObject objTitle = findTestObject(TO_TEXT_NO_REFERENSI)

        return WaitUtil.waitForElementPresent(objContainer, timeout) || 
               WaitUtil.waitForElementPresent(objTitle, timeout)
    }

    /**
     * Memverifikasi keberadaan dashboard secara formal dan mengambil screenshot evidence.
     */
    @Keyword
    static void verifyDashboard(String screenshotDir = "") {
        boolean loaded = isDashboardLoaded(20)
        if (loaded) {
            KeywordUtil.logInfo("✅ Dashboard BDS siap digunakan.")
            if (screenshotDir) {
                ScreenshotHelper.takeStepScreenshot(screenshotDir, 1, "Dashboard Siap")
            }
        } else {
            KeywordUtil.markFailedAndStop("❌ Dashboard BDS gagal dimuat!")
        }
    }

    /**
     * Memverifikasi seluruh komponen utama Dashboard BDS HOST (header BDS & 4 menu navigasi utama)
     * setelah proses Login Normal berhasil.
     */
    @Keyword
    static boolean verifyBdsHostDashboard(String screenshotDir = "", int stepNumber = 5) {
        def config = WebBaseConfig.getWebConfig()
        int timeout = (config.TIMEOUT_DURATION as Integer) ?: 30

        TestObject objHeader     = findTestObject(TO_BDS_HOST_HEADER)
        TestObject objInquiry    = findTestObject(TO_BDS_HOST_INQUIRY)
        TestObject objPengkinian = findTestObject(TO_BDS_HOST_PENGKINIAN)
        TestObject objMonitoring = findTestObject(TO_BDS_HOST_MONITORING)
        TestObject objLaporan    = findTestObject(TO_BDS_HOST_LAPORAN)
        TestObject objLoginNip   = findTestObject(TO_BDS_HOST_LOGIN_NIP)

        boolean headerOk     = VerificationHelper.verifyElementVisible(objHeader, "Header Sidebar 'BDS'", timeout) &&
                               VerificationHelper.verifyTextEquals(objHeader, "BDS", "Header Sidebar")
        boolean inquiryOk    = VerificationHelper.verifyElementVisible(objInquiry, "Menu 'Inquiry'", 10) &&
                               VerificationHelper.verifyTextEquals(objInquiry, "Inquiry", "Menu Inquiry")
        boolean pengkinianOk = VerificationHelper.verifyElementVisible(objPengkinian, "Menu 'Pengkinian Rekening'", 10) &&
                               VerificationHelper.verifyTextContains(objPengkinian, "Pengkinian Rekening", "Menu Pengkinian Rekening")
        boolean monitoringOk = VerificationHelper.verifyElementVisible(objMonitoring, "Menu 'Monitoring Pengkinian Rekening'", 10) &&
                               VerificationHelper.verifyTextEquals(objMonitoring, "Monitoring Pengkinian Rekening", "Menu Monitoring Pengkinian Rekening")
        boolean laporanOk    = VerificationHelper.verifyElementVisible(objLaporan, "Menu 'Laporan Pengkinian Rekening'", 10) &&
                               VerificationHelper.verifyTextContains(objLaporan, "Laporan Pengkinian Rekening", "Menu Laporan Pengkinian Rekening")
        boolean redirectOk   = VerificationHelper.verifyElementNotPresent(objLoginNip, "Field Input NIP Login", 3)

        boolean allValid = headerOk && inquiryOk && pengkinianOk && monitoringOk && laporanOk && redirectOk

        if (screenshotDir) {
            ScreenshotHelper.takeStepScreenshot(screenshotDir, stepNumber, "Validasi Dashboard BDS HOST")
        }

        if (allValid) {
            KeywordUtil.logInfo("✅ [PASS] Seluruh elemen Dashboard BDS HOST tervalidasi lengkap!")
            return true
        } else {
            KeywordUtil.markFailed("❌ [FAIL] Validasi komponen Dashboard BDS HOST belum terpenuhi seluruhnya!")
            return false
        }
    }
}
