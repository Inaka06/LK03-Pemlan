public class ClothingProduct extends Product {
    private String size; //ukuran produk
    private String brand; //merk produk

    //memasukkan data produk
    public ClothingProduct(int stockQuantity, String productId, String name, double price, String size, String brand){
        super(stockQuantity, productId, name, price);
        this.size = size;
        this.brand = brand;
    }

    //menghitung diskon
    @Override
    public double calculateDiscount(){
        double disc=0;
        if (size.equals("L") || size.equals("XL")){
            disc += (price*0.15);
        }
        return price-disc;
    }

    //mendapatkan info produk
    @Override
    public void getProductInfo(){
        System.out.printf("%s%s%n","NAMA PRODUK: ", name);
        System.out.printf("%s%s%n", "ID PRODUK: ", productId);
        System.out.printf("%s%f%n","HARGA PRODUK: ", price);
        System.out.printf("%s%s%n", "JUMLAH STOK: ", stockQuantity);
        System.out.printf("%s%s%n","UKURAN: ", size);
        System.out.printf("%s%s%n","MERK: ", brand);
    }
}
