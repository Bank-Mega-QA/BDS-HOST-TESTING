package utils

import java.text.DecimalFormat
import java.text.NumberFormat
import java.text.SimpleDateFormat
import com.kms.katalon.core.annotation.Keyword

/**
 * ===================================================================================================
 * 🔤 TEXTNORMALIZER — STRING, CURRENCY & DATE SANITIZER
 * ===================================================================================================
 * Membersihkan dan memformat teks, nominal uang (Rupiah), tanggal, dan nomor transaksi.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Utility Engine
 * ===================================================================================================
 */
public class TextNormalizer {

    /**
     * Membersihkan string dari whitespace berlebih, newline, dan spasi ganda.
     */
    @Keyword
    static String cleanWhitespace(String text) {
        if (!text) return ""
        return text.replaceAll("\\s+", " ").trim()
    }

    /**
     * Menghapus format Rupiah (Rp, titik, koma) menjadi angka bersih murni (misal: "Rp 100.000,00" -> 100000).
     */
    @Keyword
    static Long extractNumericValue(String currencyString) {
        if (!currencyString) return 0L
        String cleaned = currencyString.replaceAll("[^0-9]", "")
        return cleaned.isEmpty() ? 0L : cleaned.toLong()
    }

    /**
     * Mengubah angka integer/long menjadi format mata uang Rupiah standar (e.g. 150000 -> "Rp 150.000").
     */
    @Keyword
    static String formatRupiah(long amount) {
        DecimalFormat formatter = (DecimalFormat) NumberFormat.getInstance(new Locale("id", "ID"))
        return "Rp " + formatter.format(amount)
    }

    /**
     * Mengambil timestamp string saat ini untuk kebutuhan penamaan file / referensi transaksi unik.
     */
    @Keyword
    static String getCurrentTimestamp(String pattern = "yyyyMMdd_HHmmss") {
        SimpleDateFormat sdf = new SimpleDateFormat(pattern)
        return sdf.format(new Date())
    }

    /**
     * Mengecek apakah teks mengandung kata kunci tanpa memperhatikan huruf besar/kecil.
     */
    @Keyword
    static boolean containsIgnoreCase(String source, String target) {
        if (source == null || target == null) return false
        return source.toLowerCase().contains(target.toLowerCase())
    }
}
