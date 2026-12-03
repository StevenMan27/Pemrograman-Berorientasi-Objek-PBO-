/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license header
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Chelsea Eunike Limbong (41425043)
 */

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* Class PengelolaLab: nyimpen daftar ruang lab dan ngurus booking serta pembatalannya. */
public class PengelolaLab {

    /* nama lab yang dikelola */
    private String nama;

    /* daftar semua ruang. Aku pakai ArrayList karena jumlah ruangnya bisa nambah terus,
       kalau pakai array biasa ukurannya harus ditentuin dari awal. */
    private ArrayList<Ruangan> daftarRuang;

    /* constructor, ngisi nama dan nyiapin daftar ruang yang masih kosong */
    public PengelolaLab(String nama) {
        this.nama = nama;
        this.daftarRuang = new ArrayList<Ruangan>();
    }

    /* nambah ruang baru */
    public void tambahRuang(Ruangan ruang) {
        daftarRuang.add(ruang);
    }

    /* nampilin semua ruang beserta statusnya */
    public void tampilkanRuang() {
        System.out.println("Daftar ruang di " + nama + ":");
        for (Ruangan ruang : daftarRuang) {
            String status = ruang.isDalamPerbaikan() ? "diperbaiki" : "bisa dipakai";
            System.out.println("- " + ruang.getNama() + " (" + status + ", booking: "
                    + ruang.getJumlahBooking() + ")");
        }
    }

    /* nyari ruang berdasarkan nama. Kalau gak ketemu, dilempar NoSuchElementException,
       artinya "elemen yang dicari gak ada". Gak perlu ditulis throws karena exception ini
       unchecked, jadi compiler gak maksa. */
    public Ruangan cariRuang(String namaRuang) {
        for (Ruangan ruang : daftarRuang) {
            /* equalsIgnoreCase biar huruf besar kecil gak ngaruh, "lab jaringan" tetap ketemu */
            if (ruang.getNama().equalsIgnoreCase(namaRuang)) {
                return ruang;
            }
        }
        /* sampai sini berarti semua ruang sudah dicek dan gak ada yang cocok */
        throw new NoSuchElementException("Ruang \"" + namaRuang + "\" gak ada di daftar");
    }

    /* proses booking. Jam sengaja kuterima sebagai String (bukan LocalTime) karena di aplikasi
       nyata biasanya datang dari isian form berupa teks, jadi perlu diubah jadi jam dulu dan
       di situ bisa muncul DateTimeParseException. */
    public void pesanRuang(Mahasiswa mhs, String namaRuang, String jamTeks)
            throws RuangBentrokException {

        /* LocalTime.parse ngelempar DateTimeParseException kalau formatnya salah, misal "delapan".
           Format yang benar itu "08:00". Sengaja gak kutangkap di sini, biar ditangani yang manggil. */
        LocalTime jam = LocalTime.parse(jamTeks);

        /* cariRuang bisa ngelempar NoSuchElementException kalau ruangnya gak ada */
        Ruangan ruang = cariRuang(namaRuang);

        /* pesan() bisa ngelempar RuangBentrokException, gak perlu try-catch di sini
           karena method ini sudah ditulis throws */
        ruang.pesan(jam);

        /* baris di bawah cuma jalan kalau semua pengecekan di atas lolos. Kalau ada exception,
           program loncat keluar dari method ini, jadi hitungan booking gak ikut nambah. */
        mhs.tambahBooking();
        System.out.println(mhs.getNama() + " berhasil booking " + ruang.getNama()
                + " jam " + jam);
    }

    /* proses batalin booking. Berbeda dari pesanRuang, exception-nya ditangani langsung di sini
       pakai try-catch-finally, jadi yang manggil gak perlu nanganin apa-apa. */
    public void batalkanBooking(Mahasiswa mhs, String namaRuang, String jamTeks) {
        try {
            /* bagian yang berisiko ditaruh di try, yaitu parse jam dan cariRuang */
            LocalTime jam = LocalTime.parse(jamTeks);
            Ruangan ruang = cariRuang(namaRuang);
            if (ruang.batalkan(jam)) {
                mhs.kurangiBooking();
                System.out.println(mhs.getNama() + " membatalkan booking " + ruang.getNama()
                        + " jam " + jam);
            } else {
                /* jam valid dan ruang ada, tapi memang belum pernah dibooking. Ini bukan
                   exception, cukup diberitahu aja. */
                System.out.println("Gak ada booking " + ruang.getNama() + " jam " + jam + " yang bisa dibatalin");
            }
        } catch (DateTimeParseException e) {
            /* masuk sini kalau format jamnya salah */
            System.out.println("Pembatalan gagal: format jam salah (" + e.getParsedString() + ")");
        } catch (NoSuchElementException e) {
            /* masuk sini kalau ruangnya gak ada */
            System.out.println("Pembatalan gagal: " + e.getMessage());
        } finally {
            /* finally selalu jalan, baik berhasil maupun gagal. Cocok buat hal yang wajib
               kejadian terus, misalnya nyatat log. */
            System.out.println("Proses pembatalan selesai.");
        }
    }
}
