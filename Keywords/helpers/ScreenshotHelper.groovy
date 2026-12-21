package helpers

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.concurrent.atomic.AtomicInteger
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import core.WebBaseConfig

/**
 * ===================================================================================================
 * 📸 SCREENSHOTHELPER — AUTOMATED WEB SCREENSHOT & DIRECTORY ORGANIZER
 * ===================================================================================================
 * Helper pembuat folder screenshot dinamis berdasarkan hierarki modul, fitur, dan nama Test Case.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Helper Keyword
 * ===================================================================================================
 */
public class ScreenshotHelper {

    /**
     * Mengambil path direktori screenshot secara dinamis sesuai struktur folder project.
     */
    @Keyword
    @SafeVarargs
    static String getScreenshotDirectory(String module = "", String feature = "", String subFeature = "", String... scenario) {
        def config = WebBaseConfig.getWebConfig()
        String projectDir = RunConfiguration.getProjectDir()
        String screenshotDir = config.SCREENSHOT_DIR?.toString()?.trim() ?: "Screenshot"
        String testCaseName = resolveCurrentTestCaseName()

        List<String> directoryPath = [
            projectDir,
            sanitizePathPart(screenshotDir),
            sanitizePathPart(module),
            sanitizePathPart(feature),
            sanitizePathPart(subFeature)
        ]

        directoryPath.addAll(scenario.collect { sanitizePathPart(it) })
        directoryPath << sanitizePathPart(testCaseName)
        directoryPath = directoryPath.findAll { it?.trim() }

        Path path = Paths.get(directoryPath[0], directoryPath.drop(1) as String[]).normalize()

        try {
            Files.createDirectories(path)
            KeywordUtil.logInfo("✅ Screenshot folder siap: ${path}")
        } catch (Exception e) {
            KeywordUtil.markWarning("⚠️ Gagal membuat folder screenshot: ${e.message}")
        }

        return path.toString() + File.separator
    }

    /**
     * Mengambil screenshot langkah demi langkah dengan format nama terstandarisasi.
     * Contoh output: "01. Halaman Login.png"
     *
     * @param directoryPath Path folder tujuan screenshot (didapat dari getScreenshotDirectory)
     * @param stepNumber Nomor urut langkah (misal 1, 2, 3)
     * @param stepDescription Deskripsi singkat langkah (misal "Input Username dan Password")
     */
    @Keyword
    static void takeStepScreenshot(String directoryPath, int stepNumber, String stepDescription = "") {
        String formattedStep = String.format("%02d", stepNumber)
        String cleanDesc = stepDescription ? ". ${sanitizePathPart(stepDescription)}" : ""
        String filename = "${formattedStep}${cleanDesc}.png"
        String fullPath = directoryPath.endsWith(File.separator) ? "${directoryPath}${filename}" : "${directoryPath}${File.separator}${filename}"

        KeywordUtil.logInfo("📸 Mengambil Screenshot: ${filename}")
        WebUI.takeScreenshot(fullPath)
    }

    /**
     * Screenshot bernomor otomatis menggunakan counter bersama antar Screen Flow.
     * Aman dipanggil walau directoryPath / counter null (screenshot dilewati).
     *
     * @param directoryPath Folder tujuan (dari getScreenshotDirectory)
     * @param counter Counter urutan yang dibagikan Master ke setiap Screen Flow
     * @param stepDescription Deskripsi langkah, contoh "Buka Web BDS"
     */
    @Keyword
    static void takeCounterScreenshot(String directoryPath, AtomicInteger counter, String stepDescription = "") {
        if (!directoryPath?.trim() || counter == null) {
            KeywordUtil.logInfo("ℹ️ Screenshot '${stepDescription}' dilewati (directoryPath/counter kosong).")
            return
        }
        takeStepScreenshot(directoryPath, counter.getAndIncrement(), stepDescription)
    }

    /**
     * Backward compatibility untuk script lama yang memanggil takeScreenshotPath(testCaseName, filename)
     */
    @Keyword
    static void takeScreenshotPath(String testCaseName, String filename) {
        def config = WebBaseConfig.getWebConfig()
        String fullFolder = "${config.PROJECT_DIR}${File.separator}${config.SCREENSHOT_DIR}${File.separator}${testCaseName}${File.separator}"
        new File(fullFolder).mkdirs()
        WebUI.takeScreenshot("${fullFolder}${filename}")
    }

    private static String sanitizePathPart(String text) {
        if (!text?.trim()) return ""
        String stripped = text.trim().replaceAll(/^[\/\\]+|[\/\\]+$/, "")
        if (!stripped) return ""
        return stripped.replaceAll(/[\\\\/:*?"<>|]/, "-").replaceAll("\\s+", " ").trim()
    }

    private static String resolveCurrentTestCaseName() {
        String executionSourceName = RunConfiguration.getExecutionSourceName()
        if (executionSourceName) {
            return normalizeExecutionName(executionSourceName)
        }
        return "Manual_Execution"
    }

    private static String normalizeExecutionName(String text) {
        if (!text?.trim()) return ""
        String normalized = text.replace("\\", "/").replaceAll(/\.tc$/, "").replaceAll(/\.groovy$/, "").trim()
        if (normalized.contains("/")) {
            normalized = normalized.split("/")[-1]
        }
        return normalized?.trim()
    }
}
