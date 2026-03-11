public class ElectronicProduct extends Product{
    private String warrantyPeriod; //masa garansi

    //memasukkan data produk
    public ElectronicProduct(int stockQuantity, String productId, String name, double price, String warrantyPeriod){
        super(stockQuantity, productId, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    //menghitung diskon
    @Override
    public double calculateDiscount(){
        double disc=0;
        if (price > 500000){
            disc += (price*0.02);
        }
        disc += price*0.05;
        return price - disc;
    }

    //mendapatkan info produk
    @Override
    public void getProductInfo(){
        System.out.printf("%s%s%n","NAMA PRODUK: ", name);
        System.out.printf("%s%s%n", "ID PRODUK: ", productId);
        System.out.printf("%s%f%n","HARGA PRODUK: ", price);
        System.out.printf("%s%s%n", "JUMLAH STOK: ", stockQuantity);
        System.out.printf("%s%s%n","MASA GARANSI: ", warrantyPeriod);
    }
}
