import java.time.LocalDate; // mengimpor kelas LocalDate untuk menangani tanggal
// composisi dari class anggota
public class KartuAnggota { // class KartuAnggota

    private final String nomorKartu; // encapsulation nomorKartu, final karena tidak boleh diubah setelah dibuat
    private final LocalDate tanggalDaftar; // encapsulation tanggalDaftar, final karena tidak boleh diubah setelah dibuat

    public KartuAnggota(String nomorKartu) { // constructor KartuAnggota
        this.nomorKartu = nomorKartu;
        this.tanggalDaftar = LocalDate.now(); 
    }

    public String getNomorKartu() { // mengembalikan nilai nomorKartu
        return nomorKartu;
    }

    public LocalDate getTanggalDaftar() { // mengembalikan nilai tanggalDaftar
        return tanggalDaftar;
    }

    @Override // mengimplementasikan method overriding
    public String toString() {
        return "Kartu No." + nomorKartu + " (terdaftar " + tanggalDaftar + ")";
    }
}