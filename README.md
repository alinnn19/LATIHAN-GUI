# LATIHAN-GUI
# Latihan Java GUI - Form Pendaftaran Pasien

Repositori ini berisi latihan dasar pembuatan Graphical User Interface (GUI) menggunakan Java Swing untuk form pendaftaran pasien sederhana.

## Komponen GUI yang Digunakan

1. **Top-level Container Class**
   * `JFrame`: Sebagai jendela utama aplikasi.

2. **Intermediate Container Class**
   * `JPanel`: Sebagai wadah untuk mengelompokkan komponen input (`panelForm`) dan tombol (`panelTombol`).

3. **Atomic Component Class**
   * `JLabel`: Menampilkan teks label keterangan dan status pendaftaran.
   * `JTextField`: Kolom input teks untuk nama pasien dan keluhan.
   * `JComboBox`: Pilihan dropdown untuk menentukan poli tujuan.
   * `JButton`: Tombol aksi `Daftar` dan `Reset`.

4. **Layout Classes**
   * `BorderLayout`: Mengatur posisi `panelForm` di tengah (`CENTER`) dan `panelTombol` di bawah (`SOUTH`).
   * `GridLayout`: Menyusun label dan kolom input pada `panelForm` menjadi 4 baris dan 2 kolom.
   * `FlowLayout`: Layout bawaan pada `panelTombol` untuk menyejajarkan tombol secara horizontal.

5. **Listener**
   * `ActionListener` *(Event Listener Interface)*: Meng-override `actionPerformed()` pada tombol **Daftar** untuk menampilkan status pendaftaran.
   * `MouseAdapter` *(Event Adapter Class)*: Meng-override `mouseClicked()` pada tombol **Reset** untuk mengosongkan inputan.

## Screenshot Program


<img width="633" height="416" alt="image" src="https://github.com/user-attachments/assets/a7677329-cde3-41a8-a0d9-90202e5e727e" />
