/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license header
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Chelsea Eunike Limbong (41425043)
 */

/* Class Mahasiswa: orang yang booking ruang, nyimpen nama, NIM, dan jumlah booking aktifnya. */
public class Mahasiswa {

    /* nama mahasiswa */
    private String nama;

    /* NIM mahasiswa */
    private String nim;

    /* jumlah booking yang lagi aktif */
    private int jumlahBooking;

    /* constructor, jumlah booking gak perlu diisi karena mahasiswa baru pasti mulai dari 0 */
    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
        this.jumlahBooking = 0;
    }

    /* getter nama */
    public String getNama() {
        return nama;
    }

    /* getter NIM */
    public String getNim() {
        return nim;
    }

    /* getter jumlah booking */
    public int getJumlahBooking() {
        return jumlahBooking;
    }

    /* nambah hitungan booking, dipanggil setelah booking berhasil */
    public void tambahBooking() {
        jumlahBooking++;
    }

    /* ngurangin hitungan booking, dipanggil setelah booking dibatalin */
    public void kurangiBooking() {
        jumlahBooking--;
    }
}
