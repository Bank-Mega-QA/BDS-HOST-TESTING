package keywords

import com.kms.katalon.core.annotation.Keyword
import core.WebBaseConfig

/**
 * Legacy Adapter untuk Backward Compatibility.
 * Mereferensikan ke arsitektur baru core.WebBaseConfig.
 */
public class BaseConfiguration {

    @Keyword
    static def getBaseConfiguration() {
        return WebBaseConfig.getBaseConfiguration()
    }
}
