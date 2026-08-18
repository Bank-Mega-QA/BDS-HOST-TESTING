# 🤝 Panduan Kontribusi (Contributing Guidelines)

Terima kasih atas kontribusi Anda pada project **BDS Host Testing**! Dokumen ini berisi standar dan aturan main agar kode automation kita tetap rapi, modular, dan minim konflik.

---

## 🌿 Git Workflow

1. **Pull Terbaru:** Selalu mulai dengan menarik data terbaru dari branch `master` / `main`.
   ```bash
   git checkout master
   git pull origin master
   ```

2. **Buat Branch Fitur:** Gunakan format nama branch:
   - Feature: `feature/nama-fitur` (Contoh: `feature/tarik-tunai-screen`)
   - Bugfix: `fix/nama-issue` (Contoh: `fix/login-timeout-handling`)
   ```bash
   git checkout -b feature/tarik-tunai-screen
   ```

3. **Commit Messages Terstandarisasi:**
   - ✅ `feat(screens): add TarikTunaiScreen Page Object Model`
   - ✅ `fix(utils): improve safeClick JavaScript fallback on overlay`
   - ✅ `docs(guide): update User Guide with new verification helpers`
   - ❌ `update code`

4. **Push & Pull Request (PR):** Push branch Anda dan buat PR ke `master` dengan menyertakan deskripsi perubahan.

---

## 🏗️ Standar Modularitas Keywords (5-Layer Rules)

Saat menambahkan kode baru ke folder `Keywords/`, pastikan ditempatkan pada layer yang tepat:

- **`core/`**: Hanya untuk konfigurasi global dan daur hidup browser (`WebBaseConfig`, `AppManager`).
- **`utils/`**: Helper teknis level rendah (manipulasi DOM, scrolling, wait, regex string). Tidak boleh bergantung pada Object Repository spesifik bisnis.
- **`helpers/`**: Helper cross-cutting (Screenshot, Verification assertion, Modal popup, Generator data).
- **`screens/`**: Seluruh alur bisnis dan TestObject diisolasi di sini menggunakan pola **Page Object Model (POM)**.
- **`keywords/`**: Jangan menambahkan file baru di sini (khusus adapter legacy).

---

## 📝 Naming Convention (Standar Penamaan)

### 1. Test Cases (TC)
Format: `[TIPE]-[LEVEL] - [MODUL] - [DESKRIPSI]`
- **TIPE:** `P` (Positive), `N` (Negative)
- **LEVEL:** `TC` (Test Case)

**Contoh:**
- ✅ `P-TC - Login - Valid`
- ✅ `N-TC - Login - Invalid Password`
- ✅ `P-TC - Tarik Tunai - Nominal Valid`

### 2. Object Repository (OR)
Format: `[NO]. [TIPE]-[NAMA]`
- **TIPE:** `Button`, `TextField`, `Text`, `Dropdown`, `Page`, `Modal`

**Contoh:**
- `01. TextField-Username`
- `01. TextField-Password`
- `01. Button-Login`
- `02. Page-Dashboard`

---

## 🚫 Checklist Do's and Don'ts

| ✅ DO (Lakukan) | ❌ DON'T (Dilarang) |
| :--- | :--- |
| Gunakan `WaitUtil` / dynamic polling | Dilarang `WebUI.delay(X)` atau `Thread.sleep()` statis |
| Gunakan Page Object di folder `screens/` | Dilarang menumpuk puluhan `WebUI.setText` di Test Case |
| Gunakan `ScreenshotHelper.takeStepScreenshot()` | Dilarang hardcode direktori screenshot manual |
| Gunakan `GlobalVariable` dari profile | Dilarang hardcode kredensial asli di script |

---

[⬅️ Kembali ke Halaman Utama](../README.md)
