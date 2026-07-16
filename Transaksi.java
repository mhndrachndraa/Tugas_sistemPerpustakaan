import java.time.LocalDate; // mengimpor kelas LocalDate untuk menangani tanggal
import java.time.temporal.ChronoUnit; // mengimpor kelas ChronoUnit untuk menghitung selisih hari

public class Transaksi { // class Transaksi 

    private static int counter = 0; // encapsulation counter

    private final String idTransaksi; // encapsulation idTransaksi, final karena tidak boleh diubah setelah dibuat
    private final Buku buku; // encapsulation buku, final karena tidak boleh diubah setelah dibuat
    private final Anggota peminjam;  // encapsulation peminjam, final karena tidak boleh diubah setelah dibuat
    private final LocalDate tanggalPinjam; // encapsulation tanggalPinjam, final karena tidak boleh diubah setelah dibuat
    private LocalDate tanggalKembali; // null selama buku belum dikembalikan
    private boolean sudahKembali; // encapsulation sudahKembali

    public Transaksi(Buku buku, Anggota peminjam) { // constructor Transaksi
        counter++; // increment setiap kali ada transaksi baru
        this.idTransaksi = "TRX" + counter;
        this.buku = buku;
        this.peminjam = peminjam;
        this.tanggalPinjam = LocalDate.now(); 
        this.sudahKembali = false;  
    }

    public String getIdTransaksi() { // mengembalikan nilai idTransaksi
        return idTransaksi;
    }

    public Buku getBuku() { // mengembalikan nilai buku
        return buku;
    }

    public Anggota getPeminjam() { // mengembalikan nilai peminjam
        return peminjam;
    }

    public LocalDate getTanggalPinjam() { // mengembalikan nilai tanggalPinjam
        return tanggalPinjam;
    }

    public boolean isSudahKembali() { // mengembalikan nilai sudahKembali
        return sudahKembali;
    }

    public double kembalikanBuku() { // method untuk mengembalikan buku
        this.tanggalKembali = LocalDate.now();
        this.sudahKembali = true;
        buku.tambahStok();

        long lamaPinjam = ChronoUnit.DAYS.between(tanggalPinjam, tanggalKembali);
        long maksHari = peminjam.getMaksHariPinjam();
        long hariTerlambat = lamaPinjam - maksHari;


        return peminjam.hitungDenda(hariTerlambat); // mengembalikan denda yang harus dibayar anggota jika terlambat
    }

    @Override // mengimplementasikan method overriding
    public String toString() {
        String status = sudahKembali ? "Sudah kembali (" + tanggalKembali + ")" : "Sedang dipinjam";
        return idTransaksi + " | " + buku.getJudul() + " dipinjam oleh " + peminjam.getNama()
                + " sejak " + tanggalPinjam + " | " + status;
    }
}
