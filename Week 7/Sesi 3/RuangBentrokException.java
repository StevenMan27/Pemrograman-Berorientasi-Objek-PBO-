/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license header
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Chelsea Eunike Limbong (41425043)
 */

/* Ini exception buatanku sendiri, dipakai kalau ruang lab yang mau dibooking
   ternyata sudah dibooking orang lain di jam yang sama. */

/* Aku pakai extends Exception (bukan RuntimeException) supaya jadi checked exception.
   Alasannya: bentrok jadwal itu hal yang wajar kejadian di aplikasi booking, jadi compiler
   sengaja maksa yang manggil method buat nanganinnya (try-catch atau throws). */
public class RuangBentrokException extends Exception {

    /* nomor versi class, dibutuhin Java buat exception supaya gak muncul peringatan kuning di NetBeans */
    private static final long serialVersionUID = 1L;

    /* nama ruang dan jam yang bentrok, disimpan biar yang nangkep exception tahu detailnya */
    private String namaRuang;
    private String jam;

    /* constructor, butuh nama ruang dan jam. Pesan errornya dibuat otomatis di sini
       biar semua tempat yang ngelempar exception ini pesannya seragam. */
    public RuangBentrokException(String namaRuang, String jam) {
        /* super(...) ngirim pesan ke class Exception, jadi nanti bisa diambil pakai getMessage() */
        super(namaRuang + " sudah dibooking pada jam " + jam);
        this.namaRuang = namaRuang;
        this.jam = jam;
    }

    /* getter, soalnya atributnya private */
    public String getNamaRuang() {
        return namaRuang;
    }

    public String getJam() {
        return jam;
    }
}
