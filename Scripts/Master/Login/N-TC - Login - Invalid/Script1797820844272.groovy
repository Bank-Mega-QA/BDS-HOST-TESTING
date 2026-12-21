import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import java.util.concurrent.atomic.AtomicInteger
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import helpers.ScreenshotHelper

// Test data
String nip             = 'UATSTAFF5'
String invalidPassword = 'Tes'
String expectedMessage = 'INVALID PASSWORD/ENCRYPTION ALGORITHM'

// Screenshot bersama untuk seluruh Screen Flow
String screenshotDir              = ScreenshotHelper.getScreenshotDirectory('Authentication', 'Login_Normal', 'Negative')
AtomicInteger screenshotCounter   = new AtomicInteger(1)
Map<String, Object> screenshotArg = [screenshotDir: screenshotDir, screenshotCounter: screenshotCounter]

try {
    // 1. Buka web BDS - screenshot
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Buka Web BDS HOST'),
        screenshotArg, FailureHandling.STOP_ON_FAILURE)

    // 2-4. Input NIP & Kata Kunci - screenshot, lalu klik MASUK
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Input Kredensial BDS HOST'),
        screenshotArg + [nip: nip, password: invalidPassword], FailureHandling.STOP_ON_FAILURE)

    // 5. Verify 'Loading... Please Wait' (opsional) - screenshot
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Verify Loading BDS HOST'),
        screenshotArg + [expectedResult: 'invalid'], FailureHandling.OPTIONAL)

    // 6. Verify 'INVALID PASSWORD/ENCRYPTION ALGORITHM' - screenshot
    WebUI.callTestCase(findTestCase('Test Cases/Screenflow/Login/SF - Verify Login Gagal BDS HOST'),
        screenshotArg + [expectedMessage: expectedMessage], FailureHandling.STOP_ON_FAILURE)
} finally {
    // 7. Close
    WebUI.closeBrowser(FailureHandling.OPTIONAL)
}
