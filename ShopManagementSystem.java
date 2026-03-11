import java.util.ArrayList;

public class ShopManagementSystem {
    public static void main(String[] args) {
        Product[] inventory = new Product[6];

        //Buat Objek Barang
        inventory[0] = new FoodProduct(20, "F01", "Indomie Goreng", 3000.0, "20-12-2030");
        inventory[1] = new FoodProduct(5, "F02", "Susu Ultra", 6000.0, "9-11-2026");

        inventory[2] = new ElectronicProduct(10, "E01", "Mouse Logi", 150000.0, "2 Tahun");
        inventory[3] = new ElectronicProduct(3, "E02", "Keyboard Mech", 750000.0, "3 Tahun 6 Bulan");

        inventory[4] = new ClothingProduct(15, "C01", "Kaos Polos Hitam", 100000.0, "L", "Ricardo");
        inventory[5] = new ClothingProduct(8, "C02", "Jaket Hoodie Ungu", 250000.0, "XL", "HudiBagus");

        //Tampilkan semua barang
        System.out.println("=== FILKOM MART INVENTORY ===");
        for (Product p : inventory) {
            p.getProductInfo();
            System.out.println("Harga setelah diskon: Rp " + p.calculateDiscount());
            System.out.println("-----------------------------");
        }

        //Mulai simulasi transaksi
        System.out.println("\n=== TRANSAKSI ===");

        // Transaksi 1
        Transaction trans1 = new Transaction("TRX-001");
        trans1.addItem(inventory[0]);
        trans1.addItem(inventory[2], 5);

        // Transaksi 2
        Transaction trans2 = new Transaction("TRX-002");
        trans2.addItem(inventory[4], 2);
        trans2.addItem(inventory[5], 1);

        //Proses penjualan
        double sale1 = trans1.processSale();
        double sale2 = trans2.processSale();

        ArrayList<Product> semuaProdukTerjual = new ArrayList<>();
        semuaProdukTerjual.addAll(trans1.getItems());
        semuaProdukTerjual.addAll(trans2.getItems());

        //Show hasil
        System.out.println("");
        System.out.println("Total Transaksi 1: Rp " + sale1);
        System.out.println("Total Transaksi 2: Rp " + sale2);

        //Laporan Jumlah Produk Terjual
        System.out.println("\n=== LAPORAN STATISTIK ===");
        System.out.println("Total Produk Terjual: " + semuaProdukTerjual.size() + " item");
        System.out.println("Total Pendapatan: Rp " + (sale1 + sale2));

        //Mencari produk terlaris
        String produkTerlaris = "";
        int maxQty = 0;

        for (Product pInv : inventory) {
            int count = 0;
            for (Product pSold : semuaProdukTerjual) {
                if (pInv.name.equals(pSold.name)) {
                    count++;
                }
            }
            if (count > maxQty) {
                maxQty = count;
                produkTerlaris = pInv.name;
            }
        }

        System.out.println("Produk Terlaris : " + produkTerlaris + " dengan " + maxQty + " penjualan.");

        System.out.println("\n=== Update Stok ===");
        inventory[0].updateStock(30);
        inventory[3].updateStock(10, "Ada promo cuci gudang dari Grosir Rahayu");




    }
}