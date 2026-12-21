package helpers

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import utils.WaitUtil
import utils.WebElementUtil

/**
 * ===================================================================================================
 * 💬 MODALHELPER — POP-UP, SWEETALERT & MODAL DIALOG HANDLER
 * ===================================================================================================
 * Menangani interaksi dialog pop-up konfirmasi, alert browser, dan modal notifikasi Web.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Helper Keyword
 * ===================================================================================================
 */
public class ModalHelper {

    /**
     * Menerima (Accept / OK) native browser alert jika muncul.
     */
    @Keyword
    static boolean handleBrowserAlertAccept(int timeout = 5) {
        try {
            if (WebUI.verifyAlertPresent(timeout, FailureHandling.OPTIONAL)) {
                String text = WebUI.getAlertText()
                KeywordUtil.logInfo("💬 Menerima alert browser: '${text}'")
                WebUI.acceptAlert()
                return true
            }
        } catch (Exception ignored) {}
        return false
    }

    /**
     * Menolak (Dismiss / Cancel) native browser alert jika muncul.
     */
    @Keyword
    static boolean handleBrowserAlertDismiss(int timeout = 5) {
        try {
            if (WebUI.verifyAlertPresent(timeout, FailureHandling.OPTIONAL)) {
                String text = WebUI.getAlertText()
                KeywordUtil.logInfo("💬 Menolak alert browser: '${text}'")
                WebUI.dismissAlert()
                return true
            }
        } catch (Exception ignored) {}
        return false
    }

    /**
     * Menunggu modal sementara (misal: 'Loading... Please Wait') secara opsional.
     * Polling berhenti begitu modal sementara ATAU modal hasil muncul, jadi tidak menunggu sia-sia
     * saat server merespons terlalu cepat. Tidak pernah membuat test gagal.
     *
     * @param transientModal Modal sementara yang mungkin hanya tampil sekejap
     * @param resultModal Modal hasil akhir yang menandakan modal sementara sudah lewat
     * @param timeout Batas waktu polling (detik)
     * @return true jika modal sementara sempat tertangkap terlihat di layar
     */
    @Keyword
    static boolean waitOptionalTransientModal(TestObject transientModal, TestObject resultModal, int timeout = 10) {
        if (transientModal == null) return false
        List<TestObject> anchors = [transientModal]
        if (resultModal != null) anchors << resultModal

        TestObject first = WaitUtil.waitForAnyElement(anchors, timeout)
        boolean caught = first != null &&
                         first.getObjectId() == transientModal.getObjectId() &&
                         WebUI.verifyElementVisible(transientModal, FailureHandling.OPTIONAL)

        if (caught) {
            KeywordUtil.logInfo("ℹ️ [OPTIONAL] Modal sementara '${transientModal.getObjectId()}' tertangkap di layar.")
        } else {
            KeywordUtil.logInfo("ℹ️ [OPTIONAL] Modal sementara dilewati karena respons server cepat.")
        }
        return caught
    }

    /**
     * Menunggu dan mengklik tombol konfirmasi pada Modal Web / SweetAlert (e.g. Tombol "OK", "Tutup", "Ya").
     */
    @Keyword
    static boolean clickModalConfirmButton(TestObject btnConfirm, int timeout = 10) {
        if (btnConfirm == null) return false
        if (WaitUtil.waitForElementClickable(btnConfirm, timeout)) {
            KeywordUtil.logInfo("✅ Mengklik tombol konfirmasi modal...")
            return WebElementUtil.safeClick(btnConfirm)
        }
        KeywordUtil.markWarning("⚠️ Tombol konfirmasi modal tidak muncul dalam ${timeout} detik.")
        return false
    }
}
