<div align="center">

# ☕ Sistem Data Pegawai — Java OOP (`Project005`)

[![Java Build & Run Check](https://github.com/y0m4n01/uas_pbo1_251011701209/actions/workflows/java-ci.yml/badge.svg)](https://github.com/y0m4n01/uas_pbo1_251011701209/actions/workflows/java-ci.yml)
![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![NetBeans](https://img.shields.io/badge/Apache%20NetBeans-32-1B6AC6?logo=apachenetbeanside&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-22c55e)

**Implementasi Encapsulation, Inheritance, Polymorphism, Scanner & Array `Pegawai[]`**  
*UAS Pemrograman Berbasis Objek 1 — Universitas Pamulang (Kampus 3 Viktor)*

</div>

---

## 👤 Identitas
- **Mahasiswa:** Gatot Cahyo Prakoso (`251011701209` — Kelas `03SIFE005`, No. Urut `#15`)
- **Dosen Pengampu:** Rian Mohamad Said, S.Kom., M.Kom.
- **Laporan PDF:** [UAS_PBO1_251011701209_GatotCahyoPrakoso.pdf](UAS_PBO1_251011701209_GatotCahyoPrakoso.pdf)

---

## 🧱 Struktur Kelas (`package project005`)

| File | Konsep OOP | Keterangan |
| :--- | :--- | :--- |
| [`Pegawai.java`](src/project005/Pegawai.java) | Superclass & Encapsulation | Atribut `private nama` & `private gaji`, getter/setter, dan `tampilkanInfo()` |
| [`Manager.java`](src/project005/Manager.java) | Inheritance & Override | Mewarisi `Pegawai`, tambah `tunjangan`, override `tampilkanInfo()` |
| [`Staff.java`](src/project005/Staff.java) | Inheritance & Override | Mewarisi `Pegawai`, tambah `lemburJam` & `upahLembur`, override `tampilkanInfo()` |
| [`MainPegawai.java`](src/project005/MainPegawai.java) | Driver & Polymorphism | Input dinamis via `Scanner`, array `Pegawai[]`, loop `tampilkanInfo()` |

---

## 🖼️ Preview NetBeans & Output Program

| Kode `MainPegawai.java` | Output Run di NetBeans |
| :---: | :---: |
| ![MainPegawai](screenshots/nb_04_main_top.png) | ![Output NetBeans](screenshots/nb_07_output_hasil.png) |

---

## 🚀 Cara Menjalankan

```bash
mkdir -p out
javac -d out src/project005/*.java
java -cp out project005.MainPegawai
```
