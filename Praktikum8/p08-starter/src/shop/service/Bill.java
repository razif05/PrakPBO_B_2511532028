package shop.service;


public class Bill {

    public record innerBill(long subtotal, long discount, long shipping, long total) {

    }

}
