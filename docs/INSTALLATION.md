# 🚀 Instalasi & Konfigurasi — BDS Host Testing

Dokumen ini menjelaskan langkah-langkah untuk mengatur lingkungan pengembangan (*environment*) agar dapat menjalankan **BDS Host Testing Automated Test Suite**.

---

## 📋 Prasyarat (Prerequisites)

Sebelum melakukan instalasi, pastikan sistem operasi dan tools berikut sudah siap:

| Tool | Versi Rekomendasi | Deskripsi | Download |
| :--- | :--- | :--- | :--- |
| **Katalon Studio** | v9.x atau terbaru | IDE utama untuk automation test Katalon | [GitHub Releases](https://github.com/katalon-studio/katalon-studio/releases) |
| **Google Chrome** | Latest (64-bit) | Browser utama untuk eksekusi WebUI | [Download Chrome](https://www.google.com/chrome/) |
| **Git** | v2.30+ | Version control untuk clone & push repository | [Download Git](https://git-scm.com/downloads) |

---

## 📥 Panduan Instalasi Langkah-demi-Langkah

### 1. Install Katalon Studio

1. Buka halaman rilis resmi:
   👉 [https://github.com/katalon-studio/katalon-studio/releases](https://github.com/katalon-studio/katalon-studio/releases)

2. Download versi **terbaru** sesuai OS kamu:
   - **Windows** → `Katalon_Studio_Windows_64-XX.X.X.zip`
   - **macOS (Apple Silicon)** → `Katalon.Studio.Arm64.dmg`
   - **macOS (Intel)** → `Katalon.Studio.dmg`

3. **Windows:** Extract file `.zip`, lalu jalankan `katalon.exe`  
   **macOS:** Buka file `.dmg`, drag Katalon ke folder Applications

4. Buka Katalon Studio, lalu **login** dengan akun Katalon Anda.

---

### 2. Clone Repository

```bash
git clone https://github.com/Bank-Mega-QA/BDS-HOST-TESTING.git
cd BDS-HOST-TESTING
```

---

### 3. Buka Project di Katalon Studio

1. Buka **Katalon Studio**
2. Klik **Open Project**
3. Arahkan ke direktori hasil clone `BDS-HOST-TESTING/`
4. Klik **OK** — project akan otomatis memuat library dan keywords.

---

## ⚙️ Konfigurasi Global Variable

Seluruh konfigurasi kredensial, URL server UAT, delay, dan timeout diatur pada file profile:  
📂 `Profiles/default.glbl`

| GlobalVariable | Tipe | Wajib? | Deskripsi | Default Value |
| :--- | :---: | :---: | :--- | :--- |
| `G_BaseURL` | String | Ya | URL Portal Web BDS (UAT / Staging) | `http://10.14.20.156:3000/bankmega` |
| `G_Username_Staff` | String | Ya | Akun role Staff untuk transaksi | `UATSTAFF2` |
| `G_Password_Staff` | String | Ya | Password role Staff | `Bankmega2*` |
| `G_Username_SPV` | String | Opsional | Akun role Supervisor untuk approval | `""` |
| `G_Password_SPV` | String | Opsional | Password role Supervisor | `""` |
| `G_Delay_Duration` | Number | Ya | Durasi delay default (detik) | `2` |
| `G_Timeout_Duration` | Number | Ya | Durasi timeout maksimal (detik) | `30` |
| `G_Screenshot_Path` | String | Ya | Direktori dasar penyimpanan screenshot | `/Screenshot/` |
| `G_Nominal_Disetor` | String | Opsional | Nominal uji untuk Setor Tunai | `1000000` |
| `G_Nominal_Dikredit` | String | Opsional | Nominal uji untuk Debet / Tarik | `100000` |
| `G_Remarks_Message` | String | Opsional | Catatan transaksi default | `Testing` |

> ⚠️ **Penting:** Jangan pernah mem-push password production nyata ke GitHub. Gunakan selalu kredensial UAT / Dummy data.

---

## ✅ Verifikasi Instalasi

Jalankan Test Case Login untuk memastikan seluruh environment dan WebDriver berjalan dengan baik:

1. Di panel kiri, buka folder **Test Cases/Login/**
2. Klik kanan **P-TC - Login - Valid** → **Run → Chrome**
3. Katalon akan membuka Chrome, mengakses portal BDS, login, dan mengambil screenshot di folder `Screenshot/`.
4. Jika test report berwarna **HIJAU (PASSED)** → ✅ Setup selesai dan siap digunakan!

---

[⬅️ Kembali ke Halaman Utama](../README.md)
