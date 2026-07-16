public abstract class Anggota implements Peminjam { // abstract class Anggota

    protected String idAnggota; // encapsulation id Anggota
    protected String nama; // encapsulation nama

    private final KartuAnggota kartuAnggota; // encapsulation 

    public Anggota(String idAnggota, String nama) { // constructor Anggota
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.kartuAnggota = new KartuAnggota(idAnggota); // composition: Anggota memiliki KartuAnggota
    }

    public String getIdAnggota() { // mengembalikan idAnggota
        return idAnggota;
    }

    public String getNama() { // mengembalikan nama
        return nama;
    }

    public KartuAnggota getKartuAnggota() { // mengembalikan kartuAnggota
        return kartuAnggota;
    }

    public abstract void tampilkanInfo(); // abstract method untuk menampilkan info anggota

    public abstract int getMaksHariPinjam(); // abstract method untuk mendapatkan maksimal hari pinjam

    public abstract double getTarifDendaPerHari(); // abstract method untuk mendapatkan tarif denda per hari

    @Override // mengimplementasikan method pinjamBuku
    public void pinjamBuku(Buku buku) {
        System.out.println(nama + " meminjam buku: " + buku.getJudul()); // assosiasi 
    }

    @Override // mengimplementasikan method kembalikanBuku
    public double hitungDenda(long hariTerlambat) {
        if (hariTerlambat <= 0) { // tidak telat
            return 0; // tidak telat, denda = Rp0
        }
        return hariTerlambat * getTarifDendaPerHari();
    }

    public abstract String toFileString(); // abstract method untuk menyimpan data anggota ke file

    @Override // mengimplementasikan method overriding
    public String toString() {
        return "[" + idAnggota + "] " + nama;
    }
}
