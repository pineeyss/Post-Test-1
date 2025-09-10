import java.util.ArrayList;
import java.util.Scanner;

public class Post_Test_1 {
    
    static class Destinasi {
        String namaDestinasi;
        int tiketDewasa;
        int tiketAnak;

        Destinasi(String namaDestinasi, int tiketDewasa, int tiketAnak) {
            this.namaDestinasi = namaDestinasi;
            this.tiketDewasa = tiketDewasa;
            this.tiketAnak = tiketAnak;
        }
    }

    public static void main(String[] args) {
        ArrayList<Destinasi> daftarDestinasi = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int pilihanMenu;

        daftarDestinasi.add(new Destinasi("Candi Prambanan", 50000, 25000));
        daftarDestinasi.add(new Destinasi("Candi Ratu Boko", 40000, 20000));
        daftarDestinasi.add(new Destinasi("Keraton Yogyakarta", 15000, 7000));
        daftarDestinasi.add(new Destinasi("Taman Sari", 15000, 7000));
        daftarDestinasi.add(new Destinasi("Jalan Malioboro", 0, 0));
        daftarDestinasi.add(new Destinasi("Alun-Alun Kidul", 5000, 3000));
        daftarDestinasi.add(new Destinasi("Pantai Parangtritis", 10000, 5000));
        daftarDestinasi.add(new Destinasi("Pantai Indrayanti", 10000, 5000));
        daftarDestinasi.add(new Destinasi("Goa Jomblang", 500000, 0));
        daftarDestinasi.add(new Destinasi("Gunung Merapi (Lava Tour)", 150000, 100000));

        do {
            System.out.println("\n=== Aplikasi Manajemen Destinasi Wisata Jogja ===");
            System.out.println("1. Lihat daftar destinasi");
            System.out.println("2. Tambah destinasi baru");
            System.out.println("3. Ubah data destinasi");
            System.out.println("4. Hapus destinasi");
            System.out.println("5. Keluar dari program");
            System.out.print("Silakan pilih menu: ");
            pilihanMenu = scanner.nextInt();
            scanner.nextLine();

            switch (pilihanMenu) {
                case 1:
                    System.out.println("\n--- Daftar Destinasi Wisata Jogja ---");
                    if (daftarDestinasi.isEmpty()) {
                        System.out.println("Belum ada data destinasi yang tersimpan.");
                    } else {
                        System.out.println("+-----+----------------------------+---------------+---------------+");
                        System.out.println("| No. | Nama Destinasi             | Tiket Dewasa  | Tiket Anak    |");
                        System.out.println("+-----+----------------------------+---------------+---------------+");
                        for (int i = 0; i < daftarDestinasi.size(); i++) {
                            Destinasi d = daftarDestinasi.get(i);
                            System.out.printf("| %-3d | %-26s | Rp%-11d | Rp%-11d |\n", 
                                              (i + 1), d.namaDestinasi, d.tiketDewasa, d.tiketAnak);
                        }
                        System.out.println("+-----+----------------------------+---------------+---------------+");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Tambah Destinasi Baru ---");
                    System.out.print("Masukkan nama destinasi: ");
                    String namaBaru = scanner.nextLine();
                    System.out.print("Masukkan harga tiket untuk dewasa: ");
                    int tiketDewasaBaru = scanner.nextInt();
                    System.out.print("Masukkan harga tiket untuk anak-anak: ");
                    int tiketAnakBaru = scanner.nextInt();
                    daftarDestinasi.add(new Destinasi(namaBaru, tiketDewasaBaru, tiketAnakBaru));
                    System.out.println("Destinasi baru berhasil ditambahkan!");
                    break;

                case 3:
                    if (daftarDestinasi.isEmpty()) {
                        System.out.println("Tidak ada data yang bisa diubah.");
                    } else {
                        System.out.println("\n--- Ubah Data Destinasi ---");
                        for (int i = 0; i < daftarDestinasi.size(); i++) {
                            System.out.println((i + 1) + ". " + daftarDestinasi.get(i).namaDestinasi);
                        }
                        System.out.print("Pilih nomor destinasi yang mau diubah: ");
                        int pilihanUbah = scanner.nextInt();
                        scanner.nextLine();
                        if (pilihanUbah > 0 && pilihanUbah <= daftarDestinasi.size()) {
                            Destinasi d = daftarDestinasi.get(pilihanUbah - 1);
                            System.out.print("Masukkan nama baru destinasi: ");
                            d.namaDestinasi = scanner.nextLine();
                            System.out.print("Masukkan harga tiket dewasa baru: ");
                            d.tiketDewasa = scanner.nextInt();
                            System.out.print("Masukkan harga tiket anak-anak baru: ");
                            d.tiketAnak = scanner.nextInt();
                            System.out.println("Data destinasi berhasil diperbarui!");
                        } else {
                            System.out.println("Nomor destinasi tidak valid.");
                        }
                    }
                    break;

                case 4:
                    if (daftarDestinasi.isEmpty()) {
                        System.out.println("Tidak ada data yang bisa dihapus.");
                    } else {
                        System.out.println("\n--- Hapus Destinasi ---");
                        for (int i = 0; i < daftarDestinasi.size(); i++) {
                            System.out.println((i + 1) + ". " + daftarDestinasi.get(i).namaDestinasi);
                        }
                        System.out.print("Pilih nomor destinasi yang mau dihapus: ");
                        int pilihanHapus = scanner.nextInt();
                        if (pilihanHapus > 0 && pilihanHapus <= daftarDestinasi.size()) {
                            daftarDestinasi.remove(pilihanHapus - 1);
                            System.out.println("Data destinasi berhasil dihapus!");
                        } else {
                            System.out.println("Nomor destinasi tidak valid.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Terima kasih sudah menggunakan aplikasi ini. Sampai jumpa!");
                    break;

                default:
                    System.out.println("Menu yang kamu pilih tidak tersedia, coba lagi.");
            }
        } while (pilihanMenu != 5);

        scanner.close();
    }
}
