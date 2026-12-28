# Java PBO NetBeans

Kumpulan progres praktikum **Pemrograman Berorientasi Objek (PBO)** dengan Java dan Apache NetBeans, mulai dari dasar OOP sampai aplikasi penjualan desktop berbasis Java Swing dan MySQL.

## Daftar Proyek

| Folder | Materi | Class yang dijalankan |
|---|---|---|
| `Progres 8` | Class, object, encapsulation, inheritance, overloading, overriding | `BalokDemo`, `MatematikaDemo`, `TestHewan`, `TestShape`, `TestPesawat` |
| `Progres 9` | Exception handling dan GUI Swing (kalkulator, nilai mahasiswa) | `NewJFrame`, `FrmNilaiMhs` |
| `Progres 10` | Abstract class, interface, polymorphism | `Bangun2DDemo`, `MebelDemo`, `TeleponDemo`, `Zoo3Abstract` |
| `Progres 11` | CRUD data barang dan konsumen, laporan JasperReports | `MenuUtama`, `formBarang`, `FormKonsumen` |
| `Progres 12` | Transaksi penjualan, pencarian barang, cetak | `Transaksi` |
| `Progres 13` | Laporan penjualan per periode dan ekspor ke Excel | `LaporanExport` |
| `Progres 14` | Login dan backup database | `formLogin`, `BackupDatabase` |

## Teknologi

- Java (proyek dikonfigurasi untuk JDK 25)
- Apache NetBeans (proyek berbasis Ant)
- Java Swing
- MySQL / MariaDB (misalnya lewat XAMPP)

## Library Tambahan

File JAR tidak disertakan dalam repository.

| Library | Dipakai di |
|---|---|
| MySQL Connector/J 5.1.23 | Progres 11–14 |
| JasperReports 7.0.6 beserta dependensinya | Progres 11 |
| DateChooser | Progres 12 dan 13 |

## Cara Menjalankan

1. Clone repository ini.
   ```bash
   git clone https://github.com/USERNAME/java-pbo-netbeans.git
   ```
2. Di NetBeans pilih **File > Open Project**, lalu buka folder proyek yang diinginkan.
3. Untuk Progres 11–14, buka **Properties > Libraries**, hapus referensi JAR yang rusak, lalu tambahkan JAR dari komputer Anda.
4. Nyalakan MySQL, lalu impor `database/schema.sql`.
5. Klik kanan class pada tabel di atas, lalu pilih **Run File** (Shift+F6). Beberapa `Main` bawaan proyek masih kosong, jadi jangan gunakan **Run Project**.

Koneksi bawaan: host `localhost`, database `penjualan`, user `root`, tanpa password.

> `database/schema.sql` disusun ulang dari query di source code, bukan dump database asli.

## Catatan

- Path backup di `BackupDatabase.java` mengarah ke `C:\xampp\mysql\bin\mysqldump.exe` dan `D:\bckpenjualan.sql`. Sesuaikan dengan komputer Anda.
- Path laporan bersifat relatif (`src/report/`), jadi jalankan dari dalam proyek Progres 11.

## Keterbatasan

Proyek ini dibuat untuk belajar dan belum layak dipakai di lingkungan produksi:

- Query SQL masih digabung dari string sehingga rentan SQL injection. Sebaiknya gunakan `PreparedStatement`.
- Password di-hash dengan MD5, yang sudah tidak aman.
- Pesan gagal login menampilkan password yang diketik.

## Penulis

**Muhammad Zaki Al Zahir**
