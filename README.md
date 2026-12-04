# Kamus Mini (Inggris ↔ Indonesia)

Aplikasi desktop berbasis **Java Swing GUI** untuk menerjemahkan kosakata **Bahasa Inggris ke Bahasa Indonesia** maupun **Bahasa Indonesia ke Bahasa Inggris** secara instan menggunakan struktur data **`java.util.HashMap`**. Proyek ini disusun untuk memenuhi tugas Mata Kuliah **Struktur Data (Pertemuan 12)**.

## Anggota Kelompok
- **Adinda Rahmalia Jelita** (`202510370110089`) — *Backend Developer & Repository Lead* (Perancangan Dual `HashMap`, 410 data kosakata, dan *Custom Exception Handling*)
- **Raafi Achmad Rizan** (`202510370110108`) — *Frontend Developer* (Perancangan antarmuka Java Swing `KamusGUI` & integrasi aksi tombol)

## Struktur Proyek
```text
Kamus-Mini-Java-HashMap/
├── src/
│   ├── KataTidakDitemukanException.java   # Custom Exception saat kata tidak ditemukan / input kosong
│   ├── KamusService.java                  # Logika Dual HashMap & penyimpanan 410 kosakata
│   ├── KamusGUI.java                      # Antarmuka grafis (Java Swing) & pemilihan arah bahasa
│   └── Main.java                          # Entry point untuk menjalankan aplikasi GUI
└── README.md
```

## Cara Kerja Struktur Data (`java.util.HashMap`)
- **Dual HashMap (*Key-Value*):** Menggunakan dua `HashMap` terpisah (`inggrisKeIndoMap` dan `indoKeInggrisMap`) untuk menyimpan pasangan kosakata sehingga pencarian dua arah berjalan instan tanpa perlu membalik pencarian secara manual.
- **Kompleksitas Waktu $O(1)$:** Saat tombol **Terjemahkan** ditekan, program langsung memanggil `get(key)` pada `HashMap` sesuai mode bahasa yang dipilih tanpa perulangan (*looping*).
- **Custom Exception Handling:** Jika hasil `get(key)` bernilai `null`, `KamusService` melempar `KataTidakDitemukanException` yang ditangkap oleh GUI untuk menampilkan kotak dialog peringatan (`JOptionPane`) bertuliskan `"Kata tidak ada di kamus"`.

## Fitur Utama
1. **Terjemahan Dua Arah (Bolak-Balik):** Mendukung mode **Inggris $\rightarrow$ Indonesia** dan **Indonesia $\rightarrow$ Inggris** melalui dropdown pilihan bahasa.
2. **410 Kosakata Terkurasi:** Mencakup **110 istilah bidang informatika & teknologi** serta **300 kosakata umum sehari-hari** (kata benda, kata kerja, kata sifat, alam, transportasi, dan waktu).
3. **Normalisasi Input Otomatis:** Pencarian tidak sensitif terhadap huruf kapital (*case-insensitive*) dan otomatis menghapus spasi berlebih di awal/akhir kata.
4. **Validasi & Penanganan Error:** Menampilkan peringatan informatif jika kolom input dibiarkan kosong atau kata yang dicari belum tersedia di kamus.

## Cara Menjalankan Aplikasi
1. *Clone* repository ini ke komputer lokal:
   ```bash
   git clone [https://github.com/adindarahmalia/Kamus-Mini-Java-HashMap.git](https://github.com/adindarahmalia/Kamus-Mini-Java-HashMap.git)
   ```
2. Buka folder proyek menggunakan **IntelliJ IDEA** (atau IDE Java lainnya).
3. Buka file `src/Main.java`, lalu klik tombol **Run (`▶`)** pada method `main`.

## Screenshot Aplikasi

### 1. Terjemahan Inggris → Indonesia
<img width="550" height="463" alt="image" src="https://github.com/user-attachments/assets/76989ee2-a3fc-4699-b04f-5d2da1d325b6" />

### 2. Terjemahan Indonesia → Inggris
<img width="542" height="460" alt="image" src="https://github.com/user-attachments/assets/8eefc694-181f-4b04-92f8-34027915c10b" />

### 3. Peringatan Kata Tidak Ditemukan (Exception Handling)
<img width="551" height="462" alt="image" src="https://github.com/user-attachments/assets/311d58a3-8a27-4e0b-9397-8b3169e8f850" />
