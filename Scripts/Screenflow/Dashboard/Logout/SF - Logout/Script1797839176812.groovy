import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import core.WebBaseConfig
import helpers.ModalHelper
import helpers.ScreenshotHelper
import helpers.VerificationHelper

int timeout = (WebBaseConfig.getWebConfig().TIMEOUT_DURATION ?: 30) as Integer
String message = (expectedMessage ?: 'BDS HOST').toString()

TestObject objMenuLogout = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Button - Profile User Logged In')
TestObject objBtnLogout   = findTestObject('Object Repository/Dashboard/Logout/Page_BDS HOST/02. Button - Logout')
TestObject objLogin   = findTestObject('Object Repository/Login/Page_BDS HOST/00. Header - BDS HOST')

ModalHelper.clickModalConfirmButton(objMenuLogout, 5)
ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify INVALID PASSWORD ENCRYPTION ALGORITHM')

ModalHelper.clickModalConfirmButton(objBtnLogout, 5)
ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify INVALID PASSWORD ENCRYPTION ALGORITHM')

boolean title = VerificationHelper.verifyElementVisible(objLogin, "Pop-up '${message}'", timeout)
ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify Login')

if (!title) {
    KeywordUtil.markFailedAndStop("❌ Pesan title login '${message}' tidak sesuai!")
}
