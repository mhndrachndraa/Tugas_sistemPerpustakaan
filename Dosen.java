public class Dosen extends Anggota { // subclass Dosen dari Anggota

    private String nip; // unique identifier untuk Dosen

    public Dosen(String idAnggota, String nama, String nip) { // constructor Dosen
        super(idAnggota, nama);
        this.nip = nip;
    }

    public String getNip() { // mengembalikan nilai nip
        return nip;
    }

    @Override // mengimplementasikan method overriding
    public int getMaksHariPinjam() {
        return 30;
    }

    @Override // mengimplementasikan method overriding
    public double getTarifDendaPerHari() {
        return 500.0;
    }

    @Override // mengimplementasikan method overriding
    public void tampilkanInfo() {
        System.out.println("Dosen     | " + nama + " | NIP: " + nip
                + " | Maks pinjam: " + getMaksHariPinjam() + " hari"
                + " | Denda: Rp" + (int) getTarifDendaPerHari() + "/hari");
    }

    public void mengajar(Mahasiswa m) { // assosiasi: Dosen mengajar Mahasiswa
        System.out.println(nama + " mengajar " + m.getNama());
    }

    // Format: DOSEN;id;nama;nip
    @Override // mengimplementasikan method overriding
    public String toFileString() {
        return "DOSEN;" + idAnggota + ";" + nama + ";" + nip;
    }
}
