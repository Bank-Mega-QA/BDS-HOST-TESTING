package core

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.util.KeywordUtil
import internal.GlobalVariable

/**
 * ===================================================================================================
 * ⚙️ WEBBASECONFIG — CENTRALIZED WEB CONFIGURATION FOR BDS
 * ===================================================================================================
 * Kelas konfigurasi terpusat untuk pengujian WebUI BDS (Business Development System) Bank Mega.
 *
 * 🎯 Fitur:
 * 1. Menampung URL, Multi-Role Credentials (Staff, SPV), Timeout, dan Delay.
 * 2. Menyediakan fallback default jika GlobalVariable belum diset.
 * 3. Cross-platform path resolution untuk Project & Screenshot.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Core Engine
 * ===================================================================================================
 */
public class WebBaseConfig {

    public static final int DEFAULT_DELAY_SECONDS = 2
    public static final int DEFAULT_TIMEOUT_SECONDS = 30
    public static final String DEFAULT_SCREENSHOT_DIR = "Screenshot"

    /**
     * Mengambil Map konfigurasi web secara lengkap dan tervalidasi.
     *
     * @return Map berisi seluruh konfigurasi runtime BDS
     */
    @Keyword
    static Map<String, Object> getWebConfig() {
        String webUrl = getGlobalString('G_BaseURL', 'G_WEB_URL', 'WEB_URL')
        String usernameStaff = getGlobalString('G_Username_Staff', 'G_USERNAME_STAFF', 'USERNAME_STAFF')
        String passwordStaff = getGlobalString('G_Password_Staff', 'G_PASSWORD_STAFF', 'PASSWORD_STAFF')
        String usernameSpv = getGlobalString('G_Username_SPV', 'G_USERNAME_SPV', 'USERNAME_SPV')
        String passwordSpv = getGlobalString('G_Password_SPV', 'G_PASSWORD_SPV', 'PASSWORD_SPV')

        int delayDuration = getGlobalInt('G_Delay_Duration', DEFAULT_DELAY_SECONDS)
        int timeoutDuration = getGlobalInt('G_Timeout_Duration', DEFAULT_TIMEOUT_SECONDS)

        String projectDir = RunConfiguration.getProjectDir()
        String screenshotDir = getGlobalString('G_Screenshot_Path', 'G_SCREENSHOT_DIR', DEFAULT_SCREENSHOT_DIR)

        return [
            WEB_URL            : webUrl,
            USERNAME_STAFF     : usernameStaff,
            PASSWORD_STAFF     : passwordStaff,
            USERNAME_SPV       : usernameSpv,
            PASSWORD_SPV       : passwordSpv,
            DELAY_DURATION     : delayDuration,
            TIMEOUT_DURATION   : timeoutDuration,
            PROJECT_DIR        : projectDir,
            SCREENSHOT_DIR     : screenshotDir
        ]
    }

    /**
     * Backward-compatible helper untuk script yang memanggil getBaseConfiguration()
     */
    @Keyword
    static Map<String, Object> getBaseConfiguration() {
        def config = getWebConfig()
        return [
            web_url         : config.WEB_URL,
            username_staff  : config.USERNAME_STAFF,
            password_staff  : config.PASSWORD_STAFF,
            username_spv    : config.USERNAME_SPV,
            password_spv    : config.PASSWORD_SPV,
            delay_duration  : config.DELAY_DURATION,
            timeout_duration: config.TIMEOUT_DURATION,
            projectpath     : config.PROJECT_DIR,
            screenshotpath  : config.SCREENSHOT_DIR
        ]
    }

    private static String getGlobalString(String... keys) {
        for (String key in keys) {
            try {
                if (GlobalVariable."${key}" != null) {
                    String val = GlobalVariable."${key}".toString().trim()
                    if (!val.isEmpty()) return val
                }
            } catch (Exception ignored) {}
        }
        return ""
    }

    private static int getGlobalInt(String key, int defaultValue) {
        try {
            if (GlobalVariable."${key}" != null) {
                return (GlobalVariable."${key}" as Number).intValue()
            }
        } catch (Exception ignored) {}
        return defaultValue
    }
}
