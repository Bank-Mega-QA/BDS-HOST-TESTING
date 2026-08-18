# 📖 Panduan Penggunaan & Penulisan Test Case (5-Layer WebUI)

Dokumen ini berisi panduan teknis cara menulis script automation menggunakan framework **BDS Host Testing** dengan arsitektur **5-Layer Modular (Page Object Model)**.

---

## 🏗️ Standar Struktur Test Case (Template)

Setiap *Test Case* (TC) baru diawali dengan inisialisasi screenshot folder dinamis, pembukaan browser via `AppManager`, dan pemanggilan method dari layer `screens/`.

### 📋 Template Script

<details>
<summary><b>✅ Template Transaksi POSITIF (Klik untuk Membuka)</b></summary>

```groovy
import core.AppManager
import core.WebBaseConfig
import helpers.MasterHelper
import helpers.ScreenshotHelper
import helpers.VerificationHelper
import screens.LoginScreen
import screens.DashboardScreen

// --- 1. SETUP SCREENSHOT DIRECTORY DINAMIS ---
// Format: ScreenshotHelper.getScreenshotDirectory("Module", "Feature", "SubFeature", "ScenarioName")
String screenshotDir = ScreenshotHelper.getScreenshotDirectory("Authentication", "Login", "Positive")

// --- 2. OPEN BROWSER & NAVIGASI ---
MasterHelper.logStep(1, "Buka Browser dan Akses Portal BDS")
AppManager.openBrowserAndNavigate()

// --- 3. EKSEKUSI FLOW BISNIS VIA SCREEN OBJECT ---
MasterHelper.logStep(2, "Login dengan Kredensial Staff")
LoginScreen.loginAsStaff(screenshotDir)

// --- 4. VERIFIKASI AKHIR ---
MasterHelper.logStep(3, "Validasi Layar Dashboard Berhasil Dimuat")
DashboardScreen.verifyDashboard(screenshotDir)

// --- 5. CLEANUP SESSION ---
AppManager.closeBrowser()
```

</details>

<details>
<summary><b>❌ Template Transaksi NEGATIF (Klik untuk Membuka)</b></summary>

```groovy
import core.AppManager
import core.WebBaseConfig
import helpers.MasterHelper
import helpers.ScreenshotHelper
import helpers.VerificationHelper
import screens.LoginScreen

// --- 1. SETUP SCREENSHOT DIRECTORY DINAMIS ---
String screenshotDir = ScreenshotHelper.getScreenshotDirectory("Authentication", "Login", "Negative", "N-TC01_Password_Salah")

// --- 2. OPEN BROWSER & NAVIGASI ---
MasterHelper.logStep(1, "Buka Browser dan Akses Portal BDS")
AppManager.openBrowserAndNavigate()

// --- 3. LOGIN DENGAN DATA INVALID ---
MasterHelper.logStep(2, "Input Username Valid & Password Salah")
LoginScreen.performLogin("UATSTAFF2", "PasswordSalah123!", screenshotDir)

// --- 4. VERIFIKASI PESAN ERROR ---
MasterHelper.logStep(3, "Validasi Pesan Error Muncul")
// VerificationHelper.verifyElementVisible(findTestObject('Object Repository/Login/Page_Bank Mega Branch/Label_Error'), "Error Message", 10)

// --- 5. CLEANUP ---
AppManager.closeBrowser()
```

</details>

---

## 🧠 Katalog Custom Keywords (5-Layer Architecture)

Framework ini membagi seluruh keywords ke dalam 5 layer utama:

### 1. `core/` — Konfigurasi & Daur Hidup Browser
| Class | Method | Deskripsi |
| :--- | :--- | :--- |
| `WebBaseConfig` | `getWebConfig()` | Mengambil Map konfigurasi URL, Staff/SPV credentials, timeout, dan delay. |
| `AppManager` | `openBrowserAndNavigate(url)` | Membuka browser, maximize window, dan navigasi ke Base URL. |
| `AppManager` | `refreshPage()` | Refresh halaman browser. |
| `AppManager` | `clearSession()` | Hapus seluruh cookies browser. |
| `AppManager` | `closeBrowser()` | Menutup browser secara aman. |

### 2. `utils/` — Smart Dynamic Wait & Safe Interactors
| Class | Method | Deskripsi |
| :--- | :--- | :--- |
| `WaitUtil` | `waitForElementVisible(to, timeout)` | Menunggu elemen terlihat di layar. |
| `WaitUtil` | `waitForElementClickable(to, timeout)` | Menunggu elemen siap diklik. |
| `WaitUtil` | `waitForAnyElement(toList, timeout)` | Multi-anchor polling (deteksi layar sukses vs dialog error). |
| `WebElementUtil` | `safeClick(to, timeout)` | Klik aman (auto scroll into view + fallback JS click). |
| `WebElementUtil` | `safeSetText(to, text, timeout)` | Clear text dan input teks secara aman. |
| `WebElementUtil` | `selectDropdownByLabel(to, label)` | Memilih dropdown `<select>` berdasarkan teks label. |
| `ScrollUtil` | `scrollToElement(to)` | Scroll viewport ke posisi elemen. |
| `ScrollUtil` | `scrollToBottom()` / `scrollToTop()` | Scroll ke paling bawah / atas halaman. |
| `FallbackHandler` | `executeWithRetry(attempts, delay, name, action)` | Eksekusi aksi berulang jika terjadi latency atau stale DOM. |
| `TextNormalizer` | `extractNumericValue(rupiahString)` | Mengubah format `"Rp 100.000"` menjadi `100000L`. |
| `TextNormalizer` | `formatRupiah(amount)` | Mengubah angka `150000` menjadi format `"Rp 150.000"`. |

### 3. `helpers/` — Bukti Pengujian, Asersi & Dialog
| Class | Method | Deskripsi |
| :--- | :--- | :--- |
| `ScreenshotHelper` | `getScreenshotDirectory(mod, feat, sub, scen)` | Membuat folder screenshot berhierarki rapi secara otomatis. |
| `ScreenshotHelper` | `takeStepScreenshot(dir, stepNum, desc)` | Menyimpan screenshot dengan nama terstandarisasi (`01. Deskripsi.png`). |
| `VerificationHelper` | `verifyElementVisible(to, elementName, timeout)` | Asersi elemen muncul dengan pesan log terstandarisasi. |
| `VerificationHelper` | `verifyTextEquals(to, expectedText, fieldName)` | Validasi teks sama persis (whitespace sanitized). |
| `VerificationHelper` | `verifyUrlContains(substring)` | Validasi URL browser saat ini mengandung kata kunci tertentu. |
| `ModalHelper` | `handleBrowserAlertAccept()` | Menerima (OK) alert native browser. |
| `ModalHelper` | `clickModalConfirmButton(btnTo)` | Klik tombol konfirmasi modal / SweetAlert. |
| `GenerateNumberHelper` | `generateRandomNumber(length)` | Menghasilkan string angka acak. |
| `GenerateNumberHelper` | `generateTransactionReference()` | Menghasilkan nomor referensi `BDS-YYYYMMDD-XXXX`. |

### 4. `screens/` — Page Object Model (POM)
| Class | Method | Deskripsi |
| :--- | :--- | :--- |
| `LoginScreen` | `loginAsStaff(screenshotDir)` | Flow login lengkap menggunakan kredensial Staff. |
| `LoginScreen` | `loginAsSPV(screenshotDir)` | Flow login lengkap menggunakan kredensial SPV. |
| `LoginScreen` | `performLogin(user, pass, screenshotDir)` | Flow login dengan kredensial kustom (positif/negatif). |
| `DashboardScreen` | `verifyDashboard(screenshotDir)` | Validasi container dashboard dan komponen utama BDS. |

---

## 💡 Aturan & Best Practices

1. **Dilarang Hardcoded Delay:** Jangan gunakan `WebUI.delay(5)` atau `Thread.sleep()`. Gunakan method dari `WaitUtil` atau `WebElementUtil.safeClick()`.
2. **Gunakan Page Object:** Jangan memanggil `WebUI.click(findTestObject(...))` langsung di Test Case jika alurnya adalah bagian dari Page Object.
3. **Screenshot Standarisasi:** Selalu gunakan `ScreenshotHelper.takeStepScreenshot()` agar seluruh bukti pengujian tersusun rapi per skenario.
4. **Data Terpusat:** Simpan data environment pada `Profiles/default.glbl` dan akses via `WebBaseConfig.getWebConfig()`.

---

[⬅️ Kembali ke Halaman Utama](../README.md)
