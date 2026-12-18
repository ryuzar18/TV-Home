# TV Home

TV Home adalah peluncur (launcher) untuk Android TV: layar utama yang menampilkan
aplikasi TV sebagai ubin (tile) yang bisa dibuka dengan remote. Ditujukan untuk
pengguna TV yang ingin layar utama yang bersih dan cepat — tanpa iklan, tanpa
rekomendasi konten, hanya aplikasi sendiri, jam, dan wallpaper. Desain
tampilannya mengikuti Plume Launcher, dan ke-10 wallpaper-nya berasal dari
repositori Plume Launcher (lihat bagian Lisensi).

- Paket: `com.gathin.tvhome`
- Versi: 3.6.4 (versionCode 19)
- Aktivitas utama: `MainActivity` (tampil sebagai Home dan di daftar aplikasi TV)
- Persyaratan: Android 8.0 (API 26) ke atas, target SDK 34

## Cara kerja

Saat TV menyala atau tombol Home ditekan, `MainActivity` tampil sebagai layar utama.
Tata letaknya bergaya tvOS: satu baris dock yang disematkan di bawah, grid aplikasi di
atasnya, dan satu sorotan (highlight) yang berpindah mengikuti fokus remote. Baris
atas (top shelf) menampilkan nama aplikasi yang difokuskan dan aplikasi terakhir
dibuka.

Fitur utama:

- **Dock dan grid aplikasi** — aplikasi TV yang terpasang tampil sebagai ubin;
  aplikasi yang sering dipakai bisa disematkan ke dock. Mendukung kartu modul
  (`com.gathin.tvhome.category.DOCK_CARD`) dari aplikasi lain.
- **Wallpaper** — 10 wallpaper disertakan di dalam aplikasi (lihat bagian
  Konten). Saat pertama kali dibuka, wallpaper disalin ke penyimpanan aplikasi dan
  bisa dirotasi; pilihan baku adalah Moonlit Ridge.
- **Pengaturan** — `LauncherSettingsActivity`, `HomeSettingsActivity`, dan panel
  Quick Settings untuk tombol Settings di remote; tema bisa diubah lewat
  `tools/theme.sh`.
- **Input dan sumber** — pemilih input TV (HDMI/AV/tuner) lewat
  `InputsRequestActivity`, termasuk sumber Coocaa dan YaOS.
- **Jam dan screensaver** — `ClockActivity` dan screensaver `ClockDream` yang
  menampilkan jam saat TV idle.
- **Tombol Home** — `HomeKeyService` menangani remote yang mengirim
  `KEYCODE_ALL_APPS` sebagai tombol Home (misalnya Xiaomi).

Kode ditulis dalam Java polos (tanpa Kotlin), dengan AndroidX RecyclerView dan
DynamicAnimation. Pengujian unit (JUnit) ada di `app/src/test`.

## Membangun dan menguji

Membutuhkan JDK 17. Dari root repositori:

```sh
./gradlew assembleRelease   # membangun APK release
./gradlew testDebugUnitTest # menjalankan pengujian unit
```

Setiap push ke `main` juga membangun APK lewat GitHub Actions
(`.github/workflows/build.yml`); hasilnya tersedia sebagai artifact
`TvHome_v3_6_4.apk`. Penandatanganan release memakai keystore dari Secrets
repositori — keystore tidak ada di dalam repositori ini.

## Lisensi

- **Kode aplikasi** — TV Home didasarkan pada CleanYourTV oleh Gathin23,
  yang dirilis di bawah Lisensi MIT (Copyright (c) 2026 Gathin; teks lisensi
  ada di berkas `LICENSE` pada repositori upstream `Gathin23/cleanyourtv`).
  Repositori ini sendiri belum memuat berkas `LICENSE` untuk kode aplikasinya.
- **Font Outfit** (`app/src/main/res/font/outfit.ttf`) — di bawah SIL Open Font
  License 1.1, lihat `FONT-LICENSE-OFL.txt`.
- **Gambar emoji Halloween** (`halloween_pumpkin_lit.webp`,
  `halloween_pumpkin_dark.webp`, `halloween_bat.webp`, `halloween_ghost.webp`)
  — dari Microsoft Fluent Emoji 3D, di bawah Lisensi MIT, lihat
  `ICONS-LICENSE-FLUENT-EMOJI.txt`.
- **Wallpaper** — ke-10 wallpaper berasal dari Plume Launcher
  (`aradhyas8/Plume_Launcher`, Copyright (C) 2026 aradhyas8), di bawah
  GNU General Public License v3.0 (GPL-3.0); pemilik proyek Plume yang
  menyediakan file-file tersebut. Teks lengkap lisensinya ada di berkas
  `LICENSE-GPL-3.0.txt` pada repositori ini (berlaku untuk wallpaper;
  kode aplikasi tetap mengikuti bagian di atas).

## Konten

- **Tidak ada berkas video atau audio** yang disertakan di dalam repositori ini.
- **Wallpaper** — 10 gambar WebP 3840 × 2160 disertakan di
  `app/src/main/assets/wallpapers/` dan ikut terpasang bersama aplikasi:
  Alpine Dawn, Forest Mist, Coastal Dusk, Autumn Canopy, Arctic Aurora,
  Sand Dunes, Aerial River, Ocean Reef, Cherry Blossom, dan Moonlit Ridge.
  Wallpaper-walpaper ini berasal dari Plume Launcher (lihat bagian Lisensi)
  dan dilisensikan GPL-3.0.
