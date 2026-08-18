package helpers

import com.kms.katalon.core.annotation.Keyword

/**
 * ===================================================================================================
 * 🔢 GENERATENUMBERHELPER — RANDOM TEST DATA GENERATOR
 * ===================================================================================================
 * Menghasilkan data acak unik untuk keperluan pengujian formulir dan transaksi BDS.
 *
 * @author Rio, Kaela (QA Automation Team - Bank Mega BDS)
 * @category Helper Keyword
 * ===================================================================================================
 */
public class GenerateNumberHelper {

    /**
     * Menghasilkan string angka acak dengan panjang tertentu.
     */
    @Keyword
    static String generateRandomNumber(int length = 10) {
        Random rand = new Random()
        StringBuilder sb = new StringBuilder()
        for (int i = 0; i < length; i++) {
            sb.append(rand.nextInt(10))
        }
        return sb.toString()
    }

    /**
     * Menghasilkan nomor referensi transaksi acak berformat "BDS-YYYYMMDD-XXXX".
     */
    @Keyword
    static String generateTransactionReference() {
        String datePart = new Date().format("yyyyMMdd")
        String randomPart = generateRandomNumber(5)
        return "BDS-${datePart}-${randomPart}"
    }

    /**
     * Menghasilkan nomor rekening dummy 10 digit.
     */
    @Keyword
    static String generateDummyAccountNumber() {
        return "10" + generateRandomNumber(8)
    }
}
