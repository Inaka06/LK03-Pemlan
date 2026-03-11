import java.util.ArrayList; // Pakai ArrayList

/**
 *
 * @author Akhmal
 */
public class Transaction {
    private String transactionId;
    private ArrayList<Product> items;
    private int totalItems;

    // Constructor
    public Transaction(String transactionId){
        this.transactionId = transactionId;
        // Inisialisasi ArrayList kosong
        this.items = new ArrayList<>();
    }

    public String getName(int i){
        return items.get(i).getName();
    }
    public int getStok(int i){
        return items.get(i).getStok();
    }


    // Method untuk menambahkan 1 item ke dalam list
    public void addItem(Product item){
        items.add(item);
        totalItems++;
        item.ambilBarang();
    }

    // Overload method addItem apabila pembelian item lebih dari 1
    public void addItem(Product item, int quantity){
        for(int i = 0; i < quantity; i++){
            items.add(item);
            totalItems++;
            item.ambilBarang();
        }
    }

    // Hitung semua barang yang ada di dalam items
    public double processSale(){
        double total = 0;
        for(Product p : items){
            total += p.calculateDiscount();
        }

        return total;
    }

    //Method untuk keperluan perhitungan total item dan item terlaris
    public ArrayList<Product> getItems() {
        return items;
    }
}