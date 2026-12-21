import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import core.WebBaseConfig
import helpers.ModalHelper
import helpers.ScreenshotHelper
import helpers.VerificationHelper

int timeout = (WebBaseConfig.getWebConfig().TIMEOUT_DURATION ?: 30) as Integer
String message = (expectedMessage ?: 'INVALID PASSWORD/ENCRYPTION ALGORITHM').toString()

TestObject objErrorMsgNip = findTestObject('Object Repository/Login/Page_BDS HOST/00. Error - NIP Wajib Diisi')
TestObject objErrorMsgPw  = findTestObject('Object Repository/Login/Page_BDS HOST/00. Error - Password Wajib Diisi')

boolean errorVerified = VerificationHelper.verifyElementVisible(objErrorMsgNip, "Pop-up '${message}'", timeout) &&
                        VerificationHelper.verifyElementVisible(objErrorMsgPw, "Pop-up '${message}'", timeout)

ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify Empty Login')


if (!errorVerified) {
    KeywordUtil.markFailedAndStop("❌ Pesan error login '${message}' tidak sesuai!")
}
