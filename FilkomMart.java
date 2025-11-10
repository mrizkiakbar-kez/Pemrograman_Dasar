import java.util.Scanner;

class Barang {
    private String nama;
    private int hargaSatuan;
    private int jumlah;

    public Barang(String nama, int hargaSatuan, int jumlah) {
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
        this.jumlah = jumlah;
    }

    public String getNama() {
        return nama;
    }

    public int getHargaSatuan() {
        return hargaSatuan;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getSubtotal() {
        return hargaSatuan * jumlah;
    }
}

public class FilkomMart {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] daftarNama = {"Beras", "Gula", "Minyak Goreng", "Sabun", "Telur"};
        int[] daftarHarga = {55000, 10000, 56000, 15000, 2500};

        System.out.print("Masukkan jumlah jenis barang yang dibeli: ");
        int jumlahJenis = input.nextInt();
        input.nextLine();

        Barang[] keranjang = new Barang[jumlahJenis];

        for (int i = 0; i < jumlahJenis; i++) {
            System.out.println("\nData Barang ke-" + (i + 1));
            System.out.print("Nama Barang: ");
            String nama = input.nextLine();

            System.out.print("Jumlah Barang: ");
            int jumlah = input.nextInt();
            input.nextLine();

            int hargaSatuan = cariHarga(nama, daftarNama, daftarHarga);
            if (hargaSatuan == 0) {
                System.out.println("Barang \"" + nama + "\" tidak tersedia di Filkom Mart.");
            }

            keranjang[i] = new Barang(nama, hargaSatuan, jumlah);
        }

        cetakStruk(keranjang);
        input.close();
    }

    public static int cariHarga(String nama, String[] daftarNama, int[] daftarHarga) {
        for (int i = 0; i < daftarNama.length; i++) {
            if (nama.equalsIgnoreCase(daftarNama[i])) {
                return daftarHarga[i];
            }
        }
        return 0;
    }

    public static void cetakStruk(Barang[] keranjang) {
        System.out.println("\n========== STRUK PEMBELIAN FILKOM MART ==========");
        System.out.printf("%-20s %-15s %-10s %-15s\n", "Nama Barang", "Harga Satuan", "Jumlah", "Subtotal");
        System.out.println("---------------------------------------------------------------");

        int totalBelanja = 0;
        for (Barang b : keranjang) {
            int subtotal = b.getSubtotal();
            totalBelanja += subtotal;
            System.out.printf("%-20s Rp %-13d %-10d Rp %-13d\n",
                    b.getNama(), b.getHargaSatuan(), b.getJumlah(), subtotal);
        }

        System.out.println("---------------------------------------------------------------");
        System.out.printf("TOTAL BELANJA: Rp %d\n", totalBelanja);
        System.out.println("Terima kasih telah berbelanja di Filkom Mart!");
    }
}
