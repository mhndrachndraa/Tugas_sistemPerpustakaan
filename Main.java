import java.util.InputMismatchException; // mengimpor kelas InputMismatchException untuk menangani kesalahan input
import java.util.Scanner; // mengimpor kelas Scanner untuk membaca input dari pengguna

public class Main { // class Main untuk menjalankan program perpustakaan

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Perpustakaan perpustakaan = new Perpustakaan();

        boolean berjalan = true;

        while (berjalan) { // loop utama program
            tampilkanMenu(); // menampilkan menu utama
            int pilihan; // variabel untuk menyimpan pilihan menu pengguna

            try { // mencoba membaca input pengguna
                pilihan = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) { // menangani kesalahan input
                System.out.println("Input tidak valid, masukkan angka menu yang benar.\n");
                continue; // kembali ke awal loop, tidak crash
            }

            switch (pilihan) { // switch case untuk menangani pilihan menu
                case 1:
                    tambahBuku(scanner, perpustakaan);
                    break;
                case 2:
                    tambahAnggota(scanner, perpustakaan);
                    break;
                case 3:
                    pinjamBuku(scanner, perpustakaan);
                    break;
                case 4:
                    kembalikanBuku(scanner, perpustakaan);
                    break;
                case 5:
                    perpustakaan.tampilkanSemuaBuku();
                    break;
                case 6:
                    perpustakaan.tampilkanSemuaAnggota();
                    break;
                case 7:
                    perpustakaan.simpanDataKeFile();
                    break;
                case 8:
                    perpustakaan.muatDataDariFile();
                    break;
                case 0:
                    berjalan = false;
                    System.out.println("Terima kasih, sampai jumpa!");
                    break;
                default:
                    System.out.println("Menu tidak dikenali, coba lagi.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void tampilkanMenu() { // method untuk menampilkan menu utama
        System.out.println("=== SISTEM PERPUSTAKAAN STEIN ===");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Tambah Anggota");
        System.out.println("3. Pinjam Buku");
        System.out.println("4. Kembalikan Buku (hitung denda)");
        System.out.println("5. Tampilkan Semua Buku");
        System.out.println("6. Tampilkan Semua Anggota");
        System.out.println("7. Simpan Data ke File");
        System.out.println("8. Muat Data dari File");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    private static void tambahBuku(Scanner scanner, Perpustakaan perpustakaan) { // method untuk menambahkan buku baru ke perpustakaan
        System.out.print("Kode buku: ");
        String kode = scanner.nextLine().trim();
        System.out.print("Judul buku: ");
        String judul = scanner.nextLine().trim();
        System.out.print("Penulis: ");
        String penulis = scanner.nextLine().trim();
        System.out.print("Stok: ");

        int stok;
        try { // mencoba membaca input stok buku
            stok = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) { // menangani kesalahan input stok buku
            System.out.println("Stok harus angka, buku disimpan dengan stok 0.");
            stok = 0;
        }

        // Memakai constructor paling lengkap (contoh overloading di Buku.java)
        perpustakaan.tambahBuku(new Buku(kode, judul, penulis, stok)); // bentuk implementasi dari polymorphism: objek Buku dibuat dan dikirim ke method tambahBuku
    }

    private static void tambahAnggota(Scanner scanner, Perpustakaan perpustakaan) { // method untuk menambahkan anggota baru ke perpustakaan
        System.out.print("Tipe anggota (1=Mahasiswa, 2=Dosen): ");
        String tipe = scanner.nextLine().trim();

        System.out.print("ID anggota: ");
        String id = scanner.nextLine().trim();
        System.out.print("Nama: ");
        String nama = scanner.nextLine().trim();

        if (tipe.equals("1")) {
            System.out.print("NPM: ");
            String npm = scanner.nextLine().trim();
            perpustakaan.tambahAnggota(new Mahasiswa(id, nama, npm)); // bentuk implementasi dari polymorphism: objek Mahasiswa dibuat dan dikirim ke method tambahAnggota
        } else if (tipe.equals("2")) {
            System.out.print("NIP: ");
            String nip = scanner.nextLine().trim();
            perpustakaan.tambahAnggota(new Dosen(id, nama, nip));
        } else {
            System.out.println("Tipe tidak dikenali, anggota tidak ditambahkan.");
        }
    }

    private static void pinjamBuku(Scanner scanner, Perpustakaan perpustakaan) { // method untuk meminjam buku dari perpustakaan
        System.out.print("Kode buku yang dipinjam: ");
        String kodeBuku = scanner.nextLine().trim();
        System.out.print("ID anggota peminjam: ");
        String idAnggota = scanner.nextLine().trim();

        perpustakaan.pinjamBuku(kodeBuku, idAnggota);
    }

    private static void kembalikanBuku(Scanner scanner, Perpustakaan perpustakaan) { // method untuk mengembalikan buku ke perpustakaan
        System.out.print("ID transaksi yang dikembalikan (contoh: TRX1): ");
        String idTransaksi = scanner.nextLine().trim();
        perpustakaan.kembalikanBuku(idTransaksi);
    }
}
