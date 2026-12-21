import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import core.WebBaseConfig
import helpers.ScreenshotHelper
import helpers.VerificationHelper
import utils.WebElementUtil

int timeout = (WebBaseConfig.getWebConfig().TIMEOUT_DURATION ?: 30) as Integer

TestObject objUserBadge = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Button - Profile User Logged In')
TestObject objBtnLogout = findTestObject('Object Repository/Dashboard/Logout/Page_BDS HOST/02. Button - Logout')
TestObject objLoginNip  = findTestObject('Object Repository/Login/Page_BDS HOST/00. Input - NIP')
TestObject objBtnMasuk  = findTestObject('Object Repository/Login/Page_BDS HOST/00. Button - MASUK')

if (!WebElementUtil.safeClick(objUserBadge, 10)) {
    KeywordUtil.markFailedAndStop('❌ Gagal mengklik Profile Badge di header!')
}

if (!VerificationHelper.verifyElementVisible(objBtnLogout, "Tombol 'Logout'", 10)) {
    KeywordUtil.markFailedAndStop('❌ Menu dropdown Logout tidak muncul setelah klik Profile Badge!')
}

ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Menu Logout Terbuka')

if (!WebElementUtil.safeClick(objBtnLogout, 10)) {
    KeywordUtil.markFailedAndStop('❌ Gagal mengklik tombol Logout!')
}

boolean backToLogin = VerificationHelper.verifyElementVisible(objLoginNip, 'Field NIP (Halaman Login)', timeout) &&
                      VerificationHelper.verifyElementVisible(objBtnMasuk, 'Tombol MASUK (Halaman Login)', 10) &&
                      VerificationHelper.verifyElementNotPresent(objUserBadge, 'Profile Badge Header', 3)

ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify Logout Berhasil')

if (!backToLogin) {
    KeywordUtil.markFailedAndStop('❌ Gagal kembali ke halaman Login BDS HOST setelah Logout!')
}
