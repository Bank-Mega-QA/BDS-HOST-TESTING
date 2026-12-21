import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import core.WebBaseConfig
import helpers.ModalHelper
import helpers.ScreenshotHelper
import helpers.VerificationHelper
import utils.WaitUtil

int timeout = (WebBaseConfig.getWebConfig().TIMEOUT_DURATION ?: 30) as Integer

TestObject objLoading    = findTestObject('Object Repository/Login/Page_BDS HOST/00. Modal - Loading Please Wait')
TestObject objSuccessMsg = findTestObject('Object Repository/Login/Page_BDS HOST/00. Modal - Login Successfully')
TestObject objBtnOk      = findTestObject('Object Repository/Login/Page_BDS HOST/00. Modal - Button OK Success')
TestObject objHeaderBds  = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Header - BDS')
TestObject objInquiry    = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Menu - Inquiry')
TestObject objPengkinian = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Menu - Pengkinian Rekening')
TestObject objMonitoring = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Menu - Monitoring Pengkinian Rekening')
TestObject objLaporan    = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Menu - Laporan Pengkinian Rekening')
TestObject objUserBadge  = findTestObject('Object Repository/Dashboard/Page_BDS HOST/01. Button - Profile User Logged In')
TestObject objLoginNip   = findTestObject('Object Repository/Login/Page_BDS HOST/00. Input - NIP')

WaitUtil.waitForElementNotPresent(objLoading, timeout)

TestObject landedAnchor = WaitUtil.waitForAnyElement([objSuccessMsg, objHeaderBds], timeout)
if (landedAnchor != null && landedAnchor.getObjectId() == objSuccessMsg.getObjectId()) {
    ModalHelper.clickModalConfirmButton(objBtnOk, 10)
    WaitUtil.waitForElementNotPresent(objSuccessMsg, 10)
}

boolean dashboardValid = VerificationHelper.verifyElementVisible(objHeaderBds, "Header Sidebar 'BDS'", timeout) &&
                         VerificationHelper.verifyTextEquals(objHeaderBds, 'BDS', 'Header Sidebar') &&
                         VerificationHelper.verifyElementVisible(objInquiry, "Menu 'Inquiry'", 10) &&
                         VerificationHelper.verifyElementVisible(objPengkinian, "Menu 'Pengkinian Rekening'", 10) &&
                         VerificationHelper.verifyElementVisible(objMonitoring, "Menu 'Monitoring Pengkinian Rekening'", 10) &&
                         VerificationHelper.verifyElementVisible(objLaporan, "Menu 'Laporan Pengkinian Rekening'", 10) &&
                         VerificationHelper.verifyElementVisible(objUserBadge, "Profile Badge 'Logged in'", 10) &&
                         VerificationHelper.verifyElementNotPresent(objLoginNip, 'Field Input NIP Login', 3)

ScreenshotHelper.takeCounterScreenshot(screenshotDir, screenshotCounter, 'Verify Dashboard BDS HOST')

if (!dashboardValid) {
    KeywordUtil.markFailedAndStop('❌ Validasi komponen Dashboard BDS HOST gagal!')
}
