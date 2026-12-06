package shop.service;

import shop.discount.DiscountStrategy;
import shop.model.Order;
import shop.service.Bill.innerBill;

public class OrderCalculator {

    private long ratePerKg;

    public OrderCalculator(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    public innerBill calculate(Order order, DiscountStrategy discountStrategy) {
        // [R1] menghitung subtotal dari orderan
        long subtotal = 0;
        for (Order.Line line : order.lines()) {
            subtotal += line.total();
        }

        // [R2] memverifikasi apakah ada member GOLD atau tidak dan 
        // menghitung diskon yang didapat
        long discount = discountStrategy.discountFor(subtotal);

        // [R3] 
        // menghitung berat keseluruhan dari item yang diorder
        int grams = 0;
        for (Order.Line line : order.lines()) {
            grams += line.product().getWeightGram() * line.qty();
        }

        // [R4]
        // Menghitung jasa kurir dan total belanja
        long shipping = grams == 0 ? 0 : ((grams + 999) / 1000) * ratePerKg;
        long total = subtotal - discount + shipping;
        return new innerBill(subtotal, discount ,shipping, total);
    }

}
