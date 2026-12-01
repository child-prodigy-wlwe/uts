
import java.util.Scanner;

public class uts {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String nama, film, hari, kursi;
        int pilihfilm;
        int pilihhari;
        int pilihkursi;
        int jumlahtiket;
        int hargatiket;
        int popcorn = 0;
        int minuman = 0;
        int diskon = 0;
        int subtotal;
        int total;
        int uangbayar;
        int kembalian;
        // HEADER
        System.out.println("===============================");
        System.out.println("          UISI CINEMA          ");
        System.out.println("===============================");
        // INPUT NAMA
        System.out.print("Nama Pemesan : ");
        nama = input.nextLine();
        // PILIH FILM
        System.out.println("\n=== FILM HARI INI ===");
        System.out.println("1. Laskar Teknologi");
        System.out.println("2. Kode Rahasia");
        System.out.println("3. Jejak Algoritma");
        System.out.print("Pilih Film (1-3): ");
        pilihfilm = input.nextInt();
        switch (pilihfilm) {
            case 1:
                film = "Laskar Teknologi";
                break;
            case 2:
                film = "Kode Rahasia";
                break;
            case 3:
                film = "Jejak Algoritma";
                break;
            default:
                System.out.println("Pilihan film tidak valid!");
                input.close();
                return;
        }
        // PILIH HARI
        System.out.println("\n=== PILIH HARI ===");
        System.out.println("1. Senin");
        System.out.println("2. Selasa");
        System.out.println("3. Rabu");
        System.out.println("4. Kamis");
        System.out.println("5. Jumat");
        System.out.println("6. Sabtu");
        System.out.println("7. Minggu");
        System.out.print("Pilih Hari (1-7): ");
        pilihhari = input.nextInt();
        switch (pilihhari) {
            case 1:
                hari = " Hari Senin";
                break;
            case 2:
                hari = "Hari Selasa";
                break;
            case 3:
                hari = "Hari Rabu";
                break;
            case 4:
                hari = "Hari Kamis";
                break;
            case 5:
                hari = "Hari Jumat";
                break;
            case 6:
                hari = "Hari Sabtu";
                break;
            case 7:
                hari = "Hari Minggu";
                break;
            default:
                System.out.println("Pilihan hari tidak valid!");
                input.close();
                return;
        }

        // JUMLAH TIKET
        System.out.println("\n=== JUMLAH TIKET ===");
        System.out.print("Masukkan jumlah tiket (1-6): ");
        jumlahtiket = input.nextInt();

        // VALIDASI JUMLAH TIKET
        while (jumlahtiket < 1 || jumlahtiket > 6) {
            System.out.println(
                "Maaf, minimal 1 dan maksimal 6 tiket per transaksi!"
            );

            System.out.print("Masukkan jumlah tiket kembali: ");
            jumlahtiket = input.nextInt();
        }

        System.out.println(
            "Jumlah tiket berhasil dipilih: " + jumlahtiket   );

        // PILIH KURSI
        System.out.println("\n=== PILIH KURSI ===");
        System.out.println("1. Regular");
        System.out.println("2. VIP");

        System.out.print("Pilih Kursi (1-2): ");
        pilihkursi = input.nextInt();

        if (pilihkursi == 1) {
            kursi = "Regular";
            hargatiket = 50000;
        } else if (pilihkursi == 2) {
            kursi = "VIP";
            hargatiket = 65000;
        } else {
            System.out.println("Pilihan kursi tidak valid!");
            input.close();
            return;
        }

        // TAMBAHAN POPCORN
        System.out.println("\n=== TAMBAHAN MAKANAN ===");
        System.out.println("1. Ya");
        System.out.println("2. Tidak");

        System.out.print("Tambah Popcorn (1-2): ");
        int pilihpopcorn = input.nextInt();

        if (pilihpopcorn == 1) {
            popcorn = 25000;
        } else if (pilihpopcorn == 2) {
            popcorn = 0;
        } else {
            System.out.println("Pilihan popcorn tidak valid!");
            input.close();
            return;
        }

        // TAMBAHAN MINUMAN
        System.out.println("\n=== TAMBAHAN MINUMAN ===");
        System.out.println("1. Ya");
        System.out.println("2. Tidak");

        System.out.print("Tambah Minuman (1-2): ");
        int pilihminuman = input.nextInt();

        if (pilihminuman == 1) {
            minuman = 12000;
        } else if (pilihminuman == 2) {
            minuman = 0;
        } else {
            System.out.println("Pilihan minuman tidak valid!");
            input.close();
            return;
        }

        // PERHITUNGAN SUBTOTAL
        subtotal = jumlahtiket * hargatiket;

        // PERHITUNGAN DISKON
        if (jumlahtiket >= 4) {
            diskon = subtotal * 10 / 100;
        } else {
            diskon = 0;
        }

        // TOTAL PEMBAYARAN
        total = subtotal - diskon + popcorn + minuman;

        // INPUT UANG PEMBAYARAN
        System.out.println("\n=== PEMBAYARAN ===");
        System.out.println("Total Pembayaran: Rp" + total);
        System.out.print("Masukkan Uang Pembayaran: Rp");
        uangbayar = input.nextInt();

        // VALIDASI PEMBAYARAN
        while (uangbayar < total) {
            System.out.println("Uang pembayaran tidak cukup!");

            System.out.print("Masukkan uang pembayaran kembali: Rp");
            uangbayar = input.nextInt();
        }

        // HITUNG KEMBALIAN
        kembalian = uangbayar - total;

        // CETAK STRUK
        System.out.println("\n=================================");
        System.out.println("        UISI CINEMA            ");
        System.out.println("          TIKET BIOSKOP           ");
        System.out.println("=================================");

        System.out.println("Nama Pemesan: " + nama);
        System.out.println("Film       : " + film);
        System.out.println("Hari       : " + hari);
        System.out.println("Kursi      : " + kursi);
        System.out.println("Jumlah     : " + jumlahtiket + " tiket");

        System.out.println("---------------------------------");
        System.out.println("Harga Tiket: Rp" + hargatiket);
        System.out.println("Subtotal   : Rp" + subtotal);
        System.out.println("Diskon 10% : Rp" + diskon);
        System.out.println("Popcorn    : Rp" + popcorn);
        System.out.println("Minuman    : Rp" + minuman);
        System.out.println("---------------------------------");
        System.out.println("Total Bayar: Rp" + total);
        System.out.println("Uang Bayar : Rp" + uangbayar);
        System.out.println("Kembalian  : Rp" + kembalian);
        System.out.println("---------------------------------");
        System.out.println("       SELAMAT MENONTON!          ");
        System.out.println("=================================");

        input.close();
    }
}
