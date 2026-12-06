package shop.service;


/** Membuat nomor invoice berurutan: INV-1001, INV-1002, ... */
public class OrderNumberGenerator {
    public static OrderNumberGenerator instance; // bahana 1
    private int counter = 1000;

    private OrderNumberGenerator() { } // bahan 2

    public String next() {
        counter++;
        return "INV-" + counter;
    }

    public static OrderNumberGenerator getInstance() { // bahan 3
        if (instance == null) {
            instance = new OrderNumberGenerator();
        }
        return instance;
    }
}
