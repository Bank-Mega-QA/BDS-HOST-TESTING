import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import core.AppManager
import core.WebBaseConfig
import helpers.ScreenshotHelper
import helpers.VerificationHelper

def config = WebBaseConfig.getWebConfig()

TestObject objNip      = findTestObject('Object Repository/Login/Page_BDS HOST/00. Input - NIP')
TestObject objPassword = findTestObject('Object Repository/Login/Page_BDS HOST/00. Input - Password')
TestObject objBtnMasuk = findTestObject('Object Repository/Login/Page_BDS HOST/00. Button - MASUK')

AppManager.openBrowserAndNavigate(config.WEB_URL_BDS_HOST.toString())

boolean formReady = VerificationHelper.verifyElementVisible(objNip, 'Field NIP BDS HOST', 15) &&
                    VerificationHelper.verifyElementVisible(objPassword, 'Field Kata Kunci BDS HOST', 10) &&
                    VerificationHelper.verifyElementVisible(objBtnMasuk, 'Tombol MASUK BDS HOST', 10)

ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Buka Web BDS')

if (!formReady) {
    KeywordUtil.markFailedAndStop('❌ Halaman Login BDS HOST tidak berhasil dimuat!')
}
