import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import core.WebBaseConfig
import helpers.ModalHelper
import helpers.ScreenshotHelper

int timeout = (WebBaseConfig.getWebConfig().TIMEOUT_DURATION ?: 30) as Integer

Map<String, String> resultModalMapping = [
    'invalid' : 'Object Repository/Login/Page_BDS HOST/00. Modal - Invalid Password',
    'success' : 'Object Repository/Login/Page_BDS HOST/00. Modal - Login Successfully'
]

String resultKey = (expectedResult ?: 'invalid').toString().trim().toLowerCase()
TestObject objLoading     = findTestObject('Object Repository/Login/Page_BDS HOST/00. Modal - Loading Please Wait')
TestObject objResultModal = findTestObject(resultModalMapping[resultKey] ?: resultModalMapping['invalid'])

if (ModalHelper.waitOptionalTransientModal(objLoading, objResultModal, timeout)) {
    ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify Loading Please Wait')
}
