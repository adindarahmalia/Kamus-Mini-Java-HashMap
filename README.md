# Kamus Mini (Inggris – Indonesia)

Aplikasi desktop berbasis Java GUI interaktif untuk menerjemahkan kosakata Bahasa Inggris ke Bahasa Indonesia secara instan menggunakan struktur data **HashMap**. Proyek ini disusun untuk memenuhi tugas Mata Kuliah Struktur Data (Pertemuan 12).

## Anggota Kelompok
- **Adinda Rahmalia Jelita - 202510370110089** — *Backend Developer & Repository Lead* (Implementasi `java.util.HashMap`, 110 data kosakata, dan *Exception Handling*)
- **Raafi Achmad Rizan - 202510370110108** — *Frontend Developer* (Perancangan antarmuka pengguna Java Swing & integrasi tombol aksi)

## Cara Kerja Struktur Data (`java.util.HashMap`)
- **Key & Value:** Menyimpan pasangan kata kunci (`String` bahasa Inggris) dengan terjemahannya (`String` bahasa Indonesia).
- **Pencarian Instan $O(1)$:** Saat pengguna menekan tombol **Terjemahkan**, program memanggil `kamusMap.get(key)` sehingga arti kata ditemukan langsung tanpa perlu perulangan (*looping*) satu per satu.
- **Exception Handling:** Jika hasil `get(key)` bernilai `null`, program melempar `KataTidakDitemukanException` dan menampilkan kotak peringatan `"Kata tidak ada di kamus"`.

## Fitur Utama
1. Pencarian terjemahan Inggris ke Indonesia dengan kapasitas **110 kosakata** bidang informatika dan umum.
2. Normalisasi input otomatis (tidak sensitif huruf besar/kecil maupun spasi berlebih).
3. Validasi input kosong dan penanganan kata tidak ditemukan menggunakan dialog peringatan (*pop-up*).

## Screenshot Aplikasi

### 1. Pencarian Kata Berhasil
*(Tempel screenshot hasil terjemahan di sini nanti)*

### 2. Peringatan Kata Tidak Ditemukan (Exception Handling)
*(Tempel screenshot pop-up "Kata tidak ada di kamus" di sini nanti)*
