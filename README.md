# 🏢 BDS — Business Development System (Automation Test Suite)

![Katalon Studio](https://img.shields.io/badge/Katalon%20Studio-v9.x%2B-green?logo=katalon)
![Platform](https://img.shields.io/badge/Platform-WebUI-blue?logo=googlechrome)
![Architecture](https://img.shields.io/badge/Architecture-5--Layer%20Modular%20POM-purple)
![Status](https://img.shields.io/badge/Status-Active%20%26%20Production%20Ready-brightgreen)

Repositori ini berisi **Enterprise Automation Test Suite** untuk aplikasi web **BDS (Business Development System) Bank Mega** menggunakan **Katalon Studio**. Dibangun dengan **Arsitektur Modular 5-Layer (Page Object Model)** yang tangguh, anti-flaky, dan mudah di-maintain.

---

## 📑 Dokumentasi & Navigasi

| Topik | Deskripsi |
| :--- | :--- |
| **🚀 [Instalasi & Konfigurasi](docs/INSTALLATION.md)** | Panduan setup environment, Chrome driver, dan konfigurasi Global Variable. |
| **📖 [Panduan Penggunaan & Keywords](docs/USER_GUIDE.md)** | Dokumentasi lengkap 5-Layer Keywords, POM Screens, dan Template Test Case. |
| **🤝 [Aturan Kontribusi](docs/CONTRIBUTING.md)** | Git workflow, standar penamaan Test Case/Object, dan PR checklist. |

---

## 🏛️ Arsitektur Modular 5-Layer

Project ini mengadopsi arsitektur modular enterprise dari framework Revamp yang dioptimasi khusus untuk **WebUI**:

```text
Keywords/
├── ⚙️ core/           # Runtime Config & Browser Lifecycle (WebBaseConfig, AppManager)
├── 🛠️ helpers/        # Cross-cutting Helpers (ScreenshotHelper, VerificationHelper, ModalHelper, GenerateNumberHelper)
├── 📱 screens/        # Page Object Model (LoginScreen, DashboardScreen)
├── 🔧 utils/          # Smart Timing & Web Wrappers (WaitUtil, WebElementUtil, ScrollUtil, FallbackHandler, TextNormalizer)
└── 🛡️ keywords/       # Legacy Compatibility Bridge (Zero breaking changes)
```

```mermaid
graph TD
    TC["Test Cases (P-TC / N-TC)"] --> POM["Screens (Page Object Model)"]
    TC --> HELP["Helpers (Screenshot, Verification, Modal)"]
    POM --> UTIL["Utils (WaitUtil, WebElementUtil, ScrollUtil)"]
    POM --> CORE["Core (WebBaseConfig, AppManager)"]
    UTIL --> DOM["Web Browser DOM / Selenium WebDriver"]
    
    style TC fill:#1f6feb,stroke:#388bfd,stroke-width:2px,color:#fff
    style POM fill:#8957e5,stroke:#a371f7,stroke-width:2px,color:#fff
    style HELP fill:#238636,stroke:#308642,stroke-width:2px,color:#fff
    style UTIL fill:#d29922,stroke:#e3b341,stroke-width:2px,color:#fff
    style CORE fill:#f85149,stroke:#ff6b6b,stroke-width:2px,color:#fff
```

---

## ✨ Fitur Unggulan

* 🚀 **Smart Dynamic Wait**: Zero hardcoded delays (`Thread.sleep` / static delay). Menggunakan dynamic polling dengan early return di `WaitUtil`.
* 🛡️ **Safe Interactions & JS Fallback**: Otomatis scroll into view dan fallback ke `JavascriptExecutor` saat tombol/input terhalang floating overlay.
* 📸 **Automated Structured Screenshots**: Folder screenshot dibuat otomatis berdasarkan nama Test Case dan berpenomoran urut (`01. Halaman Login.png`).
* 👥 **Multi-Role Ready**: Mendukung eksekusi peran **Staff** dan **SPV (Supervisor)** langsung dari konfigurasi terpusat.
* 🧩 **Page Object Model (POM)**: Script Test Case sangat bersih, hanya 3-5 baris pemanggilan modul high-level.

---

## 🚀 Quick Start (Contoh Test Case)

```groovy
import core.AppManager
import helpers.MasterHelper
import helpers.ScreenshotHelper
import screens.LoginScreen
import screens.DashboardScreen

// 1. Setup direktori screenshot dinamis
String screenshotDir = ScreenshotHelper.getScreenshotDirectory("Authentication", "Login", "Positive")

// 2. Buka browser & login sebagai Staff
MasterHelper.logStep(1, "Akses Portal BDS & Login Staff")
AppManager.openBrowserAndNavigate()
LoginScreen.loginAsStaff(screenshotDir)

// 3. Verifikasi Dashboard BDS
MasterHelper.logStep(2, "Validasi Layar Dashboard BDS")
DashboardScreen.verifyDashboard(screenshotDir)
```

---

## 📂 Struktur Direktori Proyek

```text
BDS-HOST-TESTING/
├── Test Cases/               # Script pengujian per modul bisnis (Login, Dashboard, Tarik Tunai, Setor Tunai)
├── Test Suites/              # Kumpulan test suite & regression collection
├── Keywords/                 # Arsitektur 5-Layer Modular Keywords (Core, Helpers, Screens, Utils)
├── Object Repository/        # Web element locators terstruktur per halaman
├── Profiles/                 # Global Variable profile (default.glbl)
├── Reports/                  # Laporan hasil eksekusi (HTML / PDF / Log)
├── Screenshot/               # Bukti visual hasil eksekusi per Test Case
├── docs/                     # Dokumentasi teknis lengkap
└── README.md                 # Halaman utama
```

---

## 👨‍💻 Authors & Contributors

Project ini dikembangkan dan dikelola oleh tim **QA Automation Bank Mega**:
* **[Rio Griya Putra](https://github.com/MuchoRio)** (Lead QA Automation)
* **[Diana Wulandari](https://github.com/DianaWulan)**
* **[Salma Salsabilla Fitrah](https://github.com/salmafitrah)**
* **[Gilbert Leliak](https://github.com/GilbertLeliak19)**

---

## 🐛 Issues & Support

Menemukan kendala pada framework atau butuh bantuan teknis?  
👉 [Submit an Issue](https://github.com/Bank-Mega-QA/BDS-HOST-TESTING/issues)

---
*Internal use only. Bank Mega Quality Assurance Team.*
