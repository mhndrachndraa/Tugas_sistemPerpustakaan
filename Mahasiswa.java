
public class Mahasiswa extends Anggota { // subclass Mahasiswa dari Anggota

    private String npm; // unique identifier untuk Mahasiswa

    public Mahasiswa(String idAnggota, String nama, String npm) { // constructor Mahasiswa
        super(idAnggota, nama); // memanggil constructor superclass Anggota
        this.npm = npm;
    }

    public String getNpm() { // mengembalikan nilai npm
        return npm;
    }

    @Override // mengimplementasikan method overriding
    public int getMaksHariPinjam() { // mengembalikan nilai maksimal hari pinjam untuk Mahasiswa
        return 7;
    }

    @Override // mengimplementasikan method overriding
    public double getTarifDendaPerHari() { // mengembalikan nilai tarif denda per hari untuk Mahasiswa
        return 1000.0;
    }

    @Override // mengimplementasikan method overriding
    public void tampilkanInfo() { // menampilkan method informasi Mahasiswa
        System.out.println("Mahasiswa | " + nama + " | NPM: " + npm
                + " | Maks pinjam: " + getMaksHariPinjam() + " hari"
                + " | Denda: Rp" + (int) getTarifDendaPerHari() + "/hari");
    }

    // Format: MAHASISWA;id;nama;npm
    @Override // mengimplementasikan method overriding
    public String toFileString() {
        return "MAHASISWA;" + idAnggota + ";" + nama + ";" + npm;
    }
}
