package keywords

import com.kms.katalon.core.annotation.Keyword
import helpers.ScreenshotHelper as NewScreenshotHelper

/**
 * Legacy Adapter untuk Backward Compatibility.
 * Mereferensikan ke arsitektur baru helpers.ScreenshotHelper.
 */
public class ScreenshotHelper {

    @Keyword
    static void takeScreenshotPath(String testCaseName, String filename) {
        NewScreenshotHelper.takeScreenshotPath(testCaseName, filename)
    }
}
