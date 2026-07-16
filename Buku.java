
public class Buku { // class Buku

    private String kodeBuku; // encapsulation kodeBuku
    private String judul; // encapsulation judul
    private String penulis; // encapsulation penulis
    private int stok; // encapsulation stok

    public Buku(String kodeBuku, String judul) { // constructor Buku
        this(kodeBuku, judul, "Tidak diketahui", 0);
    }

    public Buku(String kodeBuku, String judul, int stok) { // constructor Buku
        this(kodeBuku, judul, "Tidak diketahui", stok);
    }

    public Buku(String kodeBuku, String judul, String penulis, int stok) { // constructor Buku
        this.kodeBuku = kodeBuku; 
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok; // method overloading: constructor dengan parameter berbeda
    }

    public String getKodeBuku() { // mengembalikan nilai kodeBuku
        return kodeBuku;
    }

    public String getJudul() { // mengembalikan nilai judul
        return judul;
    }

    public String getPenulis() { // mengembalikan nilai penulis
        return penulis;
    }

    public int getStok() { // mengembalikan nilai stok
        return stok;
    }

    public void setJudul(String judul) { // setter judul
        this.judul = judul;
    }

    public void setPenulis(String penulis) { // setter penulis
        this.penulis = penulis;
    }

    public void setStok(int stok) { // setter stok
        // validasi sederhana supaya stok tidak pernah negatif
        if (stok < 0) {
            this.stok = 0;
        } else {
            this.stok = stok;
        }
    }

    // ===== METHOD tambahan untuk transaksi peminjaman/pengembalian =====
    public boolean kurangiStok() {
        if (stok > 0) {
            stok--;
            return true;
        }
        return false; // stok habis, tidak bisa dipinjam
    }

    public void tambahStok() { // menambah stok buku
        stok++;
    }

    public String toFileString() { // method untuk menyimpan data buku ke file
        return kodeBuku + ";" + judul + ";" + penulis + ";" + stok;
    }

    // Parsing balik dari baris file menjadi object Buku
    public static Buku fromFileString(String baris) { // method untuk membaca data buku dari file
        String[] bagian = baris.split(";");
        String kode = bagian[0];
        String judul = bagian[1];
        String penulis = bagian[2];
        int stok = Integer.parseInt(bagian[3]);
        return new Buku(kode, judul, penulis, stok);
    }

    @Override // mengimplementasikan method overriding
    public String toString() {
        return "[" + kodeBuku + "] " + judul + " - " + penulis + " (stok: " + stok + ")";
    }
}
