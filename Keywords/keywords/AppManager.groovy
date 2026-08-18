package keywords

import com.kms.katalon.core.annotation.Keyword
import core.AppManager as CoreAppManager

/**
 * Legacy Adapter untuk Backward Compatibility.
 * Mereferensikan ke arsitektur baru core.AppManager.
 */
public class AppManager {

    @Keyword
    static void navigateURL(String customUrl = "") {
        CoreAppManager.navigateURL(customUrl)
    }
}
