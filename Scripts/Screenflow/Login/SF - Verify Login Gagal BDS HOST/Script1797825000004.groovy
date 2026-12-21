import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import core.WebBaseConfig
import helpers.ModalHelper
import helpers.ScreenshotHelper
import helpers.VerificationHelper

int timeout = (WebBaseConfig.getWebConfig().TIMEOUT_DURATION ?: 30) as Integer
String message = (expectedMessage ?: 'INVALID PASSWORD/ENCRYPTION ALGORITHM').toString()

TestObject objErrorMsg = findTestObject('Object Repository/Login/Page_BDS HOST/00. Modal - Invalid Password')
TestObject objBtnOk    = findTestObject('Object Repository/Login/Page_BDS HOST/00. Modal - Button OK Error')

boolean errorVerified = VerificationHelper.verifyElementVisible(objErrorMsg, "Pop-up '${message}'", timeout) &&
                        VerificationHelper.verifyTextContains(objErrorMsg, message, 'Pesan Error Login')

ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify INVALID PASSWORD ENCRYPTION ALGORITHM')

ModalHelper.clickModalConfirmButton(objBtnOk, 5)

if (!errorVerified) {
    KeywordUtil.markFailedAndStop("❌ Pesan error login '${message}' tidak sesuai!")
}
