# Tugas 4 - Aplikasi Inventory Barang

Aplikasi sederhana untuk mencatat data barang (inventory).
- Ada form tambah barang (Nama barang, Jumlah, Kondisi)
- Validasi: semua field wajib diisi, Jumlah harus angka
- Pindah screen pake Intent (dari list ke form tambah)
- Data disimpan lokal pake Room Database dan ditampilkan di RecyclerView

## Struktur Aplikasi
- `MainActivity` -> list data barang
- `AddItemActivity` -> form tambah barang
- `Item` -> model entitas Room
- `ItemDao` -> akses query insert & getAll
- `AppDatabase` -> konfigurasi database Room
- `ItemAdapter` -> adapter RecyclerView untuk item list

## Tools
- Gradle Wrapper : `9.2.1`
- Android Gradle Plugin : `9.0.1`
- Kotlin plugin : `2.0.21`
- ID Aplikasi : `com.example.tugas4`
