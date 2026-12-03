# Kalkulator Tagihan PDAM Premium

**Studi Kasus:** Pembayaran Tagihan Air PDAM (Java)
**Disusun oleh:** Muhammad Rafi Raharsya

---

## Latar Belakang

Air bersih merupakan kebutuhan pokok dalam kehidupan sehari-hari, mulai dari memasak, mencuci, mandi, hingga kegiatan usaha. Di banyak daerah, penyediaan air bersih dikelola oleh Perusahaan Daerah Air Minum (PDAM). Pelanggan membayar tagihan setiap bulan berdasarkan jumlah air yang digunakan, yang diukur melalui meter air.

Namun, masih banyak pelanggan yang belum memahami cara perhitungan tagihan PDAM. Tagihan tidak hanya berasal dari jumlah pemakaian, tetapi juga dipengaruhi oleh golongan pelanggan, tarif progresif per blok pemakaian, biaya beban, biaya administrasi, dan denda keterlambatan. Akibatnya, pelanggan sering kesulitan memperkirakan jumlah yang harus dibayar dan memeriksa apakah tagihan sudah sesuai.

Berdasarkan permasalahan tersebut, dibuatlah program **Kalkulator Tagihan PDAM Premium** menggunakan bahasa pemrograman Java. Program ini membantu pengguna melakukan empat jenis perhitungan:

1. Menghitung pemakaian air dari meter awal dan meter akhir.
2. Menghitung biaya air berdasarkan golongan dan tarif progresif.
3. Menghitung total tagihan beserta rinciannya.
4. Memproses pembayaran untuk mengetahui kembalian atau kekurangan.

Program dilengkapi menu interaktif dan validasi input untuk memastikan data berupa angka, tidak negatif, dan tidak melebihi batas maksimum. Untuk perhitungan pemakaian, program memastikan meter akhir tidak lebih kecil dari meter awal. Golongan pelanggan dibatasi pada pilihan 1 atau 2, dan keterlambatan pembayaran pada 0 sampai 12 bulan.

---

## Ketentuan Tarif (Simulasi)

> Tarif berikut hanya data simulasi untuk keperluan tugas dan bukan tarif resmi PDAM mana pun.

### Tarif per Blok Pemakaian

| Golongan | 0-10 m³ (Rp/m³) | 11-20 m³ (Rp/m³) | > 20 m³ (Rp/m³) |
|---|---:|---:|---:|
| Rumah Tangga | 3.000 | 4.500 | 6.500 |
| Niaga | 7.000 | 9.000 | 12.000 |

### Biaya Lainnya

| Komponen | Nilai |
|---|---:|
| Biaya beban Rumah Tangga | Rp 15.000 |
| Biaya beban Niaga | Rp 40.000 |
| Biaya administrasi | Rp 2.500 |
| Denda keterlambatan | Rp 5.000 per bulan |

---

## Algoritma

### 1. Algoritma Program Utama

1. Mulai.
2. Inisialisasi Scanner untuk menerima input pengguna.
3. Tampilkan header dan menu utama kalkulator tagihan PDAM.
4. Masukkan pilihan menu dari 1 sampai 6.
5. Periksa apakah input berupa bilangan bulat.
6. Jika input bukan angka, tampilkan pesan kesalahan.
7. Jika input berupa angka, proses pilihan dengan percabangan:
   - Pilihan 1: Menghitung pemakaian air.
   - Pilihan 2: Menghitung biaya air.
   - Pilihan 3: Menghitung total tagihan.
   - Pilihan 4: Pembayaran dan kembalian.
   - Pilihan 5: Menampilkan informasi program.
   - Pilihan 6: Keluar dari program.
   - Pilihan lainnya: Tampilkan pesan pilihan tidak tersedia.
8. Jika pilihan bukan 6, tampilkan perintah menekan ENTER, lalu tunggu pengguna menekan ENTER.
9. Kembali ke menu utama.
10. Ulangi proses sampai pengguna memilih menu 6.
11. Selesai.

### 2. Algoritma Menghitung Pemakaian Air (Menu 1)

1. Mulai.
2. Masukkan meter awal (m³), lalu validasi: angka, tidak negatif, tidak melebihi batas maksimum.
3. Masukkan meter akhir (m³), lalu validasi seperti meter awal.
4. Periksa apakah meter akhir lebih kecil dari meter awal. Jika ya, tampilkan pesan kesalahan dan minta input meter akhir kembali.
5. Hitung pemakaian = meter akhir − meter awal.
6. Tampilkan pemakaian dalam m³ dan liter (1 m³ = 1000 liter).
7. Kembali ke menu utama.
8. Selesai.

### 3. Algoritma Menghitung Biaya Air (Menu 2)

1. Mulai.
2. Masukkan golongan pelanggan (1 = Rumah Tangga, 2 = Niaga). Jika di luar 1-2, minta input kembali.
3. Masukkan pemakaian air (m³), lalu validasi angka.
4. Hitung biaya air dengan tarif progresif:
   - Jika pemakaian ≤ 10: biaya = pemakaian × tarif blok 1.
   - Jika pemakaian ≤ 20: biaya = (10 × tarif blok 1) + ((pemakaian − 10) × tarif blok 2).
   - Jika pemakaian > 20: biaya = (10 × tarif blok 1) + (10 × tarif blok 2) + ((pemakaian − 20) × tarif blok 3).
5. Tentukan kategori: pemakaian ≤ 10 hemat, ≤ 20 sedang, di atas 20 boros.
6. Tampilkan golongan, pemakaian, biaya air, dan kategori.
7. Kembali ke menu utama.
8. Selesai.

### 4. Algoritma Menghitung Total Tagihan (Menu 3)

1. Mulai.
2. Masukkan golongan, meter awal, meter akhir, dan jumlah bulan keterlambatan (0-12), dengan validasi masing-masing.
3. Hitung pemakaian = meter akhir − meter awal.
4. Hitung biaya air dengan tarif progresif (seperti menu 2).
5. Tentukan biaya beban sesuai golongan.
6. Hitung denda = bulan keterlambatan × Rp 5.000.
7. Hitung total tagihan = biaya air + biaya beban + biaya admin + denda.
8. Tampilkan rincian tagihan dan total tagihan.
9. Kembali ke menu utama.
10. Selesai.

### 5. Algoritma Pembayaran dan Kembalian (Menu 4)

1. Mulai.
2. Masukkan total tagihan dan uang yang dibayarkan, lalu validasi angka.
3. Jika uang dibayar lebih besar dari tagihan, hitung kembalian = uang dibayar − tagihan, status LUNAS.
4. Jika uang dibayar sama dengan tagihan, kembalian nol, status LUNAS.
5. Jika uang dibayar lebih kecil, hitung kekurangan = tagihan − uang dibayar, status BELUM LUNAS.
6. Tampilkan hasil pembayaran.
7. Kembali ke menu utama.
8. Selesai.

### 6. Algoritma Informasi Program (Menu 5)

1. Mulai.
2. Tampilkan nama program, versi, dan bahasa pemrograman.
3. Tampilkan tarif simulasi, biaya beban, biaya admin, dan denda.
4. Tampilkan rumus-rumus perhitungan.
5. Kembali ke menu utama.
6. Selesai.

### 7. Algoritma Keluar (Menu 6)

1. Mulai.
2. Tampilkan pesan terima kasih.
3. Tutup Scanner.
4. Selesai.

---

## Flowchart

```mermaid
flowchart TD
    A([MULAI]) --> B[Tampilkan header dan menu utama]
    B --> C[/Masukkan pilihan menu 1 sampai 6/]
    C --> D{Input bilangan bulat?}
    D -- Tidak --> E[Tampilkan pesan: pilihan harus berupa angka]
    D -- Ya --> P1{Pilihan = 1?}

    P1 -- Ya --> M1["INPUT: meter awal dan meter akhir<br/>PROSES: pemakaian = akhir - awal<br/>OUTPUT: pemakaian (m³ dan liter)"]
    P1 -- Tidak --> P2{Pilihan = 2?}

    P2 -- Ya --> M2["INPUT: golongan dan pemakaian<br/>PROSES: biaya air progresif 3 blok<br/>OUTPUT: biaya air dan kategori"]
    P2 -- Tidak --> P3{Pilihan = 3?}

    P3 -- Ya --> M3["INPUT: golongan, meter awal/akhir, bulan keterlambatan<br/>PROSES: air + beban + admin + denda<br/>OUTPUT: rincian dan total tagihan"]
    P3 -- Tidak --> P4{Pilihan = 4?}

    P4 -- Ya --> M4["INPUT: total tagihan dan uang dibayar<br/>PROSES: uang dibayar - total tagihan<br/>OUTPUT: kembalian/kekurangan, status"]
    P4 -- Tidak --> P5{Pilihan = 5?}

    P5 -- Ya --> M5["OUTPUT: informasi program, tarif simulasi, dan rumus"]
    P5 -- Tidak --> P6{Pilihan = 6?}

    P6 -- Ya --> M6[Tampilkan pesan terima kasih]
    M6 --> Z([SELESAI])
    P6 -- Tidak --> M7[Tampilkan pesan: pilihan tidak tersedia]

    E --> ENT
    M1 --> ENT
    M2 --> ENT
    M3 --> ENT
    M4 --> ENT
    M5 --> ENT
    M7 --> ENT

    ENT["Tampilkan 'Tekan ENTER' dan tunggu pengguna menekan ENTER"] --> BACK[Kembali ke menu utama]
    BACK --> B
```
