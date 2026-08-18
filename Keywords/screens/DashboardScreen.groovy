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
}
