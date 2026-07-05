# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh aplikasi pemantauan jejak karbon digital (EcoByte Tracker) menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa durasi operasional fasilitas IT (dalam jam), dan memberikan output berupa estimasi emisi karbon (dalam kg CO2) beserta status peringatan apakah emisi tersebut dalam batas aman atau kritis.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `FasilitasIT`, `PusatData`, dan `MainApp` adalah contoh dari class.

```java
public class FasilitasIT {
    ...
}

public class PusatData extends FasilitasIT {
    ...
}

public class MainApp {
    ...
}
```
2. **Object** adalah instance dari class. Pada kode ini, daftarFasilitas[0] = new FasilitasIT("Kantor Cabang Digital", 15.5); adalah contoh pembuatan object.
```java
daftarFasilitas[0] = new FasilitasIT("Kantor Cabang Digital", 15.5);
daftarFasilitas[1] = new PusatData("Server Cloud Utama", 45.0, 1.5);
```
3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, namaFasilitas dan konsumsiEnergiPerJam adalah contoh atribut.
```java
private String namaFasilitas;
private double konsumsiEnergiPerJam;
```
4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class FasilitasIT dan PusatData.
```java
public FasilitasIT(String namaFasilitas, double konsumsiEnergiPerJam) {
    this.namaFasilitas = namaFasilitas;
    this.konsumsiEnergiPerJam = konsumsiEnergiPerJam;
}

public PusatData(String namaFasilitas, double konsumsiEnergiPerJam, double faktorEfisiensiServer) {
    super(namaFasilitas, konsumsiEnergiPerJam);
    this.faktorEfisiensiServer = faktorEfisiensiServer;
}
```
5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, setNamaFasilitas dan setKonsumsiEnergiPerJam adalah contoh method mutator.
```java
public void setNamaFasilitas(String namaFasilitas) {
    this.namaFasilitas = namaFasilitas;
}

public void setKonsumsiEnergiPerJam(double konsumsiEnergiPerJam) {
    this.konsumsiEnergiPerJam = konsumsiEnergiPerJam;
}
```
6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, getNamaFasilitas dan getKonsumsiEnergiPerJam adalah contoh method accessor.
```java
public String getNamaFasilitas() {
    return namaFasilitas;
}

public double getKonsumsiEnergiPerJam() {
    return konsumsiEnergiPerJam;
}
```
7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut pada class FasilitasIT dan PusatData dienkapsulasi.
```java
private String namaFasilitas;
private double konsumsiEnergiPerJam;
```
8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, PusatData mewarisi FasilitasIT dengan sintaks extends.
```java
public class PusatData extends FasilitasIT {
    ...
}
```
9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Pada kode ini, method hitungEmisi(double) di PusatData merupakan override dari method hitungEmisi di class induk FasilitasIT karena memiliki cara perhitungan yang berbeda.
```java
@Override
public double hitungEmisi(double durasiJam) {
    return durasiJam * getKonsumsiEnergiPerJam() * faktorEfisiensiServer * 0.411;
}
```
10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi if else untuk menentukan status kritis emisi.
```java
if (totalEmisi > 50.0) {
    System.out.println("⚠️ STATUS: Kritis! Emisi melebihi batas hijau harian perusahaan.");
} else {
    System.out.println("✅ STATUS: Aman. Operasional masih dalam batas ramah lingkungan.");
}
```
11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop for untuk memproses array objek dan while untuk validasi input.
```java
for (int i = 0; i < daftarFasilitas.length; i++) {
    ...
    while (!inputValid) {
        ...
    }
}
```
12. **Input Output** Sederhana digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class Scanner untuk menerima input angka dan method System.out.println untuk menampilkan output ke konsol.
```java
Scanner input = new Scanner(System.in);
System.out.print("Masukkan durasi operasional fasilitas hari ini (dalam Jam): ");
durasi = Double.parseDouble(input.nextLine());

System.out.printf("Estimasi Emisi Karbon yang Dihasilkan: %.2f kg CO2\n", totalEmisi);
```
13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, FasilitasIT[] daftarFasilitas = new FasilitasIT[2]; adalah contoh penggunaan array untuk menyimpan objek.
```java
FasilitasIT[] daftarFasilitas = new FasilitasIT[2];
```
14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan try catch untuk menangani error apabila pengguna memasukkan format angka yang salah (huruf) atau nilai negatif.
```java
try {
    durasi = Double.parseDouble(input.nextLine());
    if (durasi < 0) {
        throw new IllegalArgumentException("Durasi tidak boleh bernilai negatif!");
    }
    inputValid = true;
} catch (NumberFormatException e) {
    System.out.println("[ERROR] Input harus berupa angka desimal/bulat! Silakan coba lagi.");
} catch (IllegalArgumentException e) {
    System.out.println("[ERROR] " + e.getMessage());
}
```
## Usulan nilai
| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Muhammad Edya Rosadi
NPM: 2110010001
