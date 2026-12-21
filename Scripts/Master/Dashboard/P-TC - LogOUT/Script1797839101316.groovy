import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import java.util.concurrent.atomic.AtomicInteger
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import helpers.ScreenshotHelper

// Test data
String nip      = 'UATSTAFF5'
String password = 'Bankmega6$'

// Screenshot bersama untuk seluruh Screen Flow
String screenshotDir              = ScreenshotHelper.getScreenshotDirectory('Authentication', 'Login_Normal', 'Positive')
AtomicInteger screenshotCounter   = new AtomicInteger(1)
Map<String, Object> screenshotArg = [screenshotDir: screenshotDir, screenshotCounter: screenshotCounter]

try {
    // 1. Buka web BDS - screenshot
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Buka Web BDS HOST'),
        screenshotArg, FailureHandling.STOP_ON_FAILURE)

    // 2-4. Input NIP = UATSTAFF5, Kata Kunci = Bankmega6$ - screenshot, lalu klik MASUK
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Input Kredensial BDS HOST'),
        screenshotArg + [nip: nip, password: password], FailureHandling.STOP_ON_FAILURE)

    // 5. Verify Dashboard BDS HOST - screenshot
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Verify Dashboard BDS HOST'),
        screenshotArg, FailureHandling.STOP_ON_FAILURE)
	
    // 6. Logout
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Logout BDS HOST'),
        screenshotArg, FailureHandling.STOP_ON_FAILURE)
} finally {
    WebUI.closeBrowser(FailureHandling.OPTIONAL)
}
