abstract class Product {
    public String productId;
    public String name;
    public double price;
    public int stockQuantity;
    public String reason;

    Product(){

    }
    //memasukkan data produk
    Product(int stockQuantity, String productId, String name, double price){
        this.stockQuantity = stockQuantity;
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    //getter nama
    public String getName(){
        return this.name;
    }

    //getter stok
    public int getStok(){
        return this.stockQuantity;
    }

    //method untuk mengurangi stok barang ketika terjual
    public void ambilBarang(){
        stockQuantity--;
    }

    //method meng-update stok yang tersisa
    public void updateStock(int quantity){
        stockQuantity = quantity;
        System.out.println("Stok " + this.name + " sekarang adalah " + stockQuantity);
    }

    //overload method updateStock jika ada kondisi tertentu
    public void updateStock(int quantity, String reason){
        stockQuantity = quantity;
        this.reason = reason;
        System.out.println("Stok " + this.name + " sekarang adalah " + stockQuantity);
        System.out.println("Stok " + this.name + " di-update karena: " + reason);
    }

    //di-extend di subclass
    public abstract double calculateDiscount();

    //mendapatkan info produk
    public void getProductInfo(){
        System.out.printf("%s%s","NAMA PRODUK: ", name);
        System.out.printf("%s%s", "ID PRODUK: ", productId);
        System.out.printf("%s%f","HARGA PRODUK: ", price);
        System.out.printf("%s%s", "JUMLAH STOK: ", stockQuantity);
    }
}
