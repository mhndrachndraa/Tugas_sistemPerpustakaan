import java.io.BufferedReader; // mengimpor kelas BufferedReader untuk membaca file teks
import java.io.BufferedWriter; // mengimpor kelas BufferedWriter untuk menulis file teks
import java.io.FileReader; // mengimpor kelas FileReader untuk membaca file teks
import java.io.FileWriter; // mengimpor kelas FileWriter untuk menulis file teks
import java.io.IOException; // mengimpor kelas IOException untuk menangani kesalahan input/output
import java.util.ArrayList; // mengimpor kelas ArrayList untuk menyimpan koleksi data
import java.util.List; // mengimpor kelas List untuk menyimpan koleksi data

public class Perpustakaan { // class Perpustakaan

    private final List<Buku> koleksiBuku; // encapsulation koleksiBuku, final karena tidak boleh diubah setelah dibuat
    private final List<Anggota> daftarAnggota; // encapsulation daftarAnggota, final karena tidak boleh diubah setelah dibuat
    private final List<Transaksi> daftarTransaksi; // encapsulation daftarTransaksi, final karena tidak boleh diubah setelah dibuat

    private static final String FILE_BUKU = "data_buku.txt"; // nama file untuk menyimpan data buku
    private static final String FILE_ANGGOTA = "data_anggota.txt"; // nama file untuk menyimpan data anggota

    public Perpustakaan() { 
        this.koleksiBuku = new ArrayList<>();
        this.daftarAnggota = new ArrayList<>();
        this.daftarTransaksi = new ArrayList<>();
    }

    // ================= BUKU =================
    public void tambahBuku(Buku buku) { // method menambahkan buku
        koleksiBuku.add(buku);
        System.out.println("Buku berhasil ditambahkan: " + buku);
    }

    public Buku cariBukuByKode(String kode) { // methode mencari buku berdasarkan kode
        for (Buku b : koleksiBuku) { 
            if (b.getKodeBuku().equalsIgnoreCase(kode)) {
                return b;
            }
        }
        return null; // tidak ditemukan
    }

    public void tampilkanSemuaBuku() { // method menampilkan semua buku
        if (koleksiBuku.isEmpty()) {
            System.out.println("Belum ada data buku.");
            return;
        }
        System.out.println("=== DAFTAR BUKU ===");
        for (Buku b : koleksiBuku) {
            System.out.println(b);
        }
    }

    // ================= ANGGOTA =================
    public void tambahAnggota(Anggota anggota) { // method menambahkan anggota
        daftarAnggota.add(anggota);
        System.out.println("Anggota berhasil ditambahkan.");
    }

    public Anggota cariAnggotaById(String id) { // method mencari anggota berdasarkan id 
        for (Anggota a : daftarAnggota) {
            if (a.getIdAnggota().equalsIgnoreCase(id)) {
                return a;
            }
        }
        return null;
    }

    public void tampilkanSemuaAnggota() { // method menampilkan semua anggota
        if (daftarAnggota.isEmpty()) {
            System.out.println("Belum ada data anggota.");
            return;
        }
        System.out.println("=== DAFTAR ANGGOTA ===");

        for (Anggota a : daftarAnggota) {
            a.tampilkanInfo();
        }
    }

    // ================= TRANSAKSI PEMINJAMAN =================
    public boolean pinjamBuku(String kodeBuku, String idAnggota) { // function untuk meminjam buku
        Buku buku = cariBukuByKode(kodeBuku); // mencari buku berdasarkan kode
        Anggota anggota = cariAnggotaById(idAnggota); // mencari anggota berdasarkan id

        if (buku == null) { // pengkondisian jika buku tidak ditemukan
            System.out.println("Buku dengan kode " + kodeBuku + " tidak ditemukan.");
            return false;
        }
        if (anggota == null) { // pengkondisian jika anggota tidak ditemukan
            System.out.println("Anggota dengan id " + idAnggota + " tidak ditemukan.");
            return false;
        }
        if (!buku.kurangiStok()) { // pengkondisian jika stok buku habis
            System.out.println("Stok buku \"" + buku.getJudul() + "\" habis, tidak bisa dipinjam.");
            return false;
        }

        anggota.pinjamBuku(buku); // assosiasi: anggota meminjam buku
        Transaksi transaksi = new Transaksi(buku, anggota); // membuat objek transaksi baru
        daftarTransaksi.add(transaksi); // menambahkan transaksi ke daftar transaksi
        System.out.println("Peminjaman berhasil dicatat: " + transaksi.getIdTransaksi()); // mencatat id transaksi 
        return true;
    }

    public void kembalikanBuku(String idTransaksi) { // method untuk mengembalikan buku berdasarkan id transaksi
        for (Transaksi t : daftarTransaksi) {
            if (t.getIdTransaksi().equalsIgnoreCase(idTransaksi) && !t.isSudahKembali()) {
                double denda = t.kembalikanBuku();
                System.out.println("Buku \"" + t.getBuku().getJudul() + "\" berhasil dikembalikan.");
                if (denda > 0) {
                    System.out.println("Terlambat! Denda yang harus dibayar: Rp" + (int) denda);
                } else {
                    System.out.println("Tidak telat, denda: Rp0");
                }
                return;
            }
        }
        System.out.println("Transaksi dengan id " + idTransaksi + " tidak ditemukan / sudah dikembalikan.");
    }

    public void tampilkanSemuaTransaksi() { // method untuk menampilkan semua transaksi peminjaman
        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi peminjaman.");
            return;
        }
        System.out.println("=== DAFTAR TRANSAKSI ===");
        for (Transaksi t : daftarTransaksi) {
            System.out.println(t);
        }
    }

    public void simpanDataKeFile() { // method untuk menyimpan data buku dan anggota ke file teks
        // try-with-resources otomatis menutup file, aman dari resource leak
        try (BufferedWriter writerBuku = new BufferedWriter(new FileWriter(FILE_BUKU))) {
            for (Buku b : koleksiBuku) {
                writerBuku.write(b.toFileString());
                writerBuku.newLine();
            }
        } catch (IOException e) { // menangani kesalahan input/output saat menyimpan data buku
            System.out.println("Gagal menyimpan data buku: " + e.getMessage());
            return;
        }

        try (BufferedWriter writerAnggota = new BufferedWriter(new FileWriter(FILE_ANGGOTA))) { // menangani kesalahan input/output saat menyimpan data anggota
            for (Anggota a : daftarAnggota) {
                writerAnggota.write(a.toFileString());
                writerAnggota.newLine();
            }
        } catch (IOException e) { // menangani kesalahan input/output saat menyimpan data anggota
            System.out.println("Gagal menyimpan data anggota: " + e.getMessage());
            return;
        }

        System.out.println("Semua data berhasil disimpan ke " + FILE_BUKU + " dan " + FILE_ANGGOTA);
    }

    public void muatDataDariFile() { // method untuk memuat data buku dan anggota dari file teks
        // ----- Muat data buku -----
        try (BufferedReader readerBuku = new BufferedReader(new FileReader(FILE_BUKU))) {
            koleksiBuku.clear();
            String baris;
            while ((baris = readerBuku.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue; // lewati baris kosong, contoh debugging: cegah error parsing
                }
                try {
                    koleksiBuku.add(Buku.fromFileString(baris));
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Baris buku rusak/dilewati: " + baris);
                }
            }
        } catch (IOException e) {
            System.out.println("Belum ada file data buku tersimpan (" + FILE_BUKU + ").");
        }

        // ----- Muat data anggota -----
        try (BufferedReader readerAnggota = new BufferedReader(new FileReader(FILE_ANGGOTA))) {
            daftarAnggota.clear();
            String baris;
            while ((baris = readerAnggota.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] bagian = baris.split(";");
                    String tipe = bagian[0];
                    String id = bagian[1];
                    String nama = bagian[2];
                    String infoTambahan = bagian[3];

                    if (tipe.equalsIgnoreCase("MAHASISWA")) {
                        daftarAnggota.add(new Mahasiswa(id, nama, infoTambahan));
                    } else if (tipe.equalsIgnoreCase("DOSEN")) {
                        daftarAnggota.add(new Dosen(id, nama, infoTambahan));
                    } else {
                        System.out.println("Tipe anggota tidak dikenali, baris dilewati: " + baris);
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Baris anggota rusak/dilewati: " + baris);
                }
            }
        } catch (IOException e) {
            System.out.println("Belum ada file data anggota tersimpan (" + FILE_ANGGOTA + ").");
        }

        System.out.println("Proses memuat data selesai.");
    }
}
