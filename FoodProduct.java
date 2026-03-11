public class FoodProduct extends Product {
    private String expiryDate; //tanggal kadaluarsa

    //memasukkan data produk
    public FoodProduct(int stockQuantity, String productId, String name, double price, String expiryDate){
        super(stockQuantity, productId, name, price);
        this.expiryDate = expiryDate;
    }

    //menghitung diskon
    @Override
    public double calculateDiscount(){
        double disc = 0;
        if (stockQuantity > 10){
            disc = (price * 0.1);
        }
        return price - disc; // Kembalikan hasil, jangan price -= disc
    }

    //mendapatkan info produk
    @Override
    public void getProductInfo(){
        System.out.printf("%s%s%n","NAMA PRODUK: ", name);
        System.out.printf("%s%s%n", "ID PRODUK: ", productId);
        System.out.printf("%s%f%n","HARGA PRODUK: ", price);
        System.out.printf("%s%s%n", "JUMLAH STOK: ", stockQuantity);
        System.out.printf("%s%s%n","TANGGAL KADALUARSA: ", expiryDate);
    }
}
