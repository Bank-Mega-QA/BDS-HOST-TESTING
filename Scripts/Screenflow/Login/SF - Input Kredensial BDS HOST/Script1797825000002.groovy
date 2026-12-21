import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import helpers.ScreenshotHelper
import utils.WebElementUtil

TestObject objNip      = findTestObject('Object Repository/Login/Page_BDS HOST/00. Input - NIP')
TestObject objPassword = findTestObject('Object Repository/Login/Page_BDS HOST/00. Input - Password')
TestObject objBtnMasuk = findTestObject('Object Repository/Login/Page_BDS HOST/00. Button - MASUK')

KeywordUtil.logInfo("🔑 Input NIP: ${nip}")
if (!WebElementUtil.safeSetText(objNip, nip.toString())) {
    KeywordUtil.markFailedAndStop('❌ Gagal mengisi NIP!')
}

if (!WebElementUtil.safeSetText(objPassword, password.toString())) {
    KeywordUtil.markFailedAndStop('❌ Gagal mengisi Kata Kunci!')
}

ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Input NIP dan Kata Kunci')

if (!WebElementUtil.safeClick(objBtnMasuk)) {
    KeywordUtil.markFailedAndStop('❌ Gagal menekan tombol MASUK!')
}
