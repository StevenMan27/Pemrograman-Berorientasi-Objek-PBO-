/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license header
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Chelsea Eunike Limbong (41425043)
 */

import java.time.LocalTime;
import java.util.ArrayList;

/* Class Ruangan: nyimpen data satu ruang lab beserta jam-jam yang sudah dibooking. */
public class Ruangan {

    /* nama ruang, misalnya "Lab Jaringan" */
    private String nama;

    /* kalau true berarti ruangnya lagi diperbaiki dan gak bisa dibooking sama sekali */
    private boolean dalamPerbaikan;

    /* jam-jam yang sudah dibooking. Pakai ArrayList karena jumlah bookingnya bisa nambah terus.
       Tipenya LocalTime biar jam bisa dibandingin dengan benar, gak cuma teks. */
    private ArrayList<LocalTime> jamTerpakai;

    /* constructor, ruang baru pasti belum ada booking jadi daftarnya kosong */
    public Ruangan(String nama, boolean dalamPerbaikan) {
        this.nama = nama;
        this.dalamPerbaikan = dalamPerbaikan;
        this.jamTerpakai = new ArrayList<LocalTime>();
    }

    /* getter nama */
    public String getNama() {
        return nama;
    }

    /* getter status perbaikan */
    public boolean isDalamPerbaikan() {
        return dalamPerbaikan;
    }

    /* getter jumlah booking yang sudah masuk */
    public int getJumlahBooking() {
        return jamTerpakai.size();
    }

    /* method ini bisa ngelempar RuangBentrokException, makanya wajib ditulis throws.
       Alasannya: exception ini checked, jadi compiler minta kita ngasih tahu ke yang manggil
       kalau method ini bisa gagal. */
    public void pesan(LocalTime jam) throws RuangBentrokException {
        /* ruang yang lagi diperbaiki jelas gak boleh dipakai. Aku pakai IllegalStateException
           karena masalahnya ada di kondisi ruangnya, bukan di jam yang dikirim. Ini sengaja
           kulempar pakai throw karena Java gak tahu sendiri kalau ruang itu lagi diperbaiki. */
        if (dalamPerbaikan) {
            throw new IllegalStateException(nama + " lagi diperbaiki, belum bisa dipakai");
        }
        /* kalau jam itu sudah ada di daftar, berarti bentrok, lempar exception buatanku */
        if (jamTerpakai.contains(jam)) {
            throw new RuangBentrokException(nama, jam.toString());
        }
        /* kalau lolos dua pengecekan di atas, jamnya aman dan disimpan */
        jamTerpakai.add(jam);
    }

    /* batalin booking di jam tertentu. Hasilnya true kalau memang ada yang dibatalin,
       false kalau jam itu ternyata gak pernah dibooking. */
    public boolean batalkan(LocalTime jam) {
        return jamTerpakai.remove(jam);
    }
}
