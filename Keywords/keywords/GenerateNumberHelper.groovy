package keywords

import com.kms.katalon.core.annotation.Keyword
import helpers.GenerateNumberHelper as NewGenerateNumberHelper

/**
 * Legacy Adapter untuk Backward Compatibility.
 * Mereferensikan ke arsitektur baru helpers.GenerateNumberHelper.
 */
public class GenerateNumberHelper {

    @Keyword
    static String generateRandomNumber(int length = 10) {
        return NewGenerateNumberHelper.generateRandomNumber(length)
    }
}
