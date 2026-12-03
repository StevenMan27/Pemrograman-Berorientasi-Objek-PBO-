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
import java.util.NoSuchElementException;

/* Class driver: tempat program mulai jalan. Di sini semua class dibuat objeknya dan
   semua method dipanggil, termasuk semua jenis exception yang sudah dibuat. */
public class LabDriver {

    /* method bantu buat nyoba satu booking lengkap dengan penanganan exception-nya.
       Dibuat terpisah biar main() gak berantakan karena try-catch-nya dipakai berkali-kali. */
    static void cobaPesan(PengelolaLab lab, Mahasiswa mhs, String ruang, String jam) {
        try {
            /* pesanRuang ditulis throws, jadi pemanggilannya wajib ada di dalam try */
            lab.pesanRuang(mhs, ruang, jam);
        } catch (DateTimeParseException e) {
            /* jamnya gak bisa dibaca. getMessage() ngasih tahu bagian mana yang salah */
            System.out.println("Gagal: format jam salah, harusnya kayak 08:00. Pesan Java: " + e.getMessage());
        } catch (NoSuchElementException e) {
            /* ruangnya gak ada di daftar */
            System.out.println("Gagal: " + e.getMessage());
        } catch (IllegalStateException e) {
            /* ruangnya lagi diperbaiki */
            System.out.println("Gagal: " + e.getMessage());
        } catch (RuangBentrokException e) {
            /* exception buatanku. getNamaRuang() dan getJam() ngasih tahu detail bentroknya */
            System.out.println("Gagal: " + e.getMessage() + " [" + e.getNamaRuang() + ", " + e.getJam() + "]");
        } finally {
            /* finally jalan terus di tiap percobaan, jadi garis pemisah ini selalu kecetak
               walaupun ada exception */
            System.out.println("Booking selesai diproses.");
            System.out.println("--------------------------------");
        }
    }

    public static void main(String[] args) {
        /* bikin pengelola, mahasiswa, dan tiga ruang. Lab Multimedia sengaja dibuat lagi
           diperbaiki, buat nyoba IllegalStateException nanti. */
        PengelolaLab lab = new PengelolaLab("Lab IT Del");
        Mahasiswa chelsea = new Mahasiswa("Chelsea", "41425043");
        lab.tambahRuang(new Ruangan("Lab Jaringan", false));
        lab.tambahRuang(new Ruangan("Lab Basis Data", false));
        lab.tambahRuang(new Ruangan("Lab Multimedia", true));

        lab.tampilkanRuang();
        System.out.println("--------------------------------");

        /* percobaan 1: semuanya benar, jadi booking berhasil */
        cobaPesan(lab, chelsea, "Lab Jaringan", "08:00");

        /* percobaan 2: ruang dan jam yang sama dibooking lagi -> RuangBentrokException */
        cobaPesan(lab, chelsea, "Lab Jaringan", "08:00");

        /* percobaan 3: jam ditulis "delapan" -> DateTimeParseException */
        cobaPesan(lab, chelsea, "Lab Basis Data", "delapan");

        /* percobaan 4: ruang lagi diperbaiki -> IllegalStateException */
        cobaPesan(lab, chelsea, "Lab Multimedia", "10:00");

        /* percobaan 5: ruangnya gak ada -> NoSuchElementException */
        cobaPesan(lab, chelsea, "Lab Siluman", "10:00");

        /* percobaan 6: ngebatalin booking yang ada, berhasil */
        lab.batalkanBooking(chelsea, "Lab Jaringan", "08:00");
        System.out.println("--------------------------------");

        /* percobaan 7: ngebatalin di ruang yang gak ada, exception-nya ditangani di dalam
           batalkanBooking jadi di sini gak perlu try-catch */
        lab.batalkanBooking(chelsea, "Lab Siluman", "08:00");
        System.out.println("--------------------------------");

        /* percobaan 8: manggil langsung method di class Ruangan. pesan() ditulis throws,
           jadi di sini juga wajib pakai try-catch. Booking jam 13:00 dua kali supaya bentrok. */
        Ruangan ruangBaru = new Ruangan("Lab Pemrograman", false);
        try {
            ruangBaru.pesan(LocalTime.of(13, 0));
            ruangBaru.pesan(LocalTime.of(13, 0));
        } catch (RuangBentrokException e) {
            System.out.println("Langsung dari Ruangan: " + e.getMessage());
            /* dibatalin dulu, baru bisa dibooking lagi */
            ruangBaru.batalkan(LocalTime.of(13, 0));
            System.out.println("Booking " + ruangBaru.getNama() + " sekarang " + ruangBaru.getJumlahBooking());
        } finally {
            System.out.println("Percobaan langsung selesai.");
        }
        System.out.println("--------------------------------");

        /* terakhir, nampilin kondisi akhir ruang dan jumlah booking mahasiswa */
        lab.tampilkanRuang();
        System.out.println(chelsea.getNama() + " (" + chelsea.getNim() + ") masih punya "
                + chelsea.getJumlahBooking() + " booking aktif.");
    }
}
