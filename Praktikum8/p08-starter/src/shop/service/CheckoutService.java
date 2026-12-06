package shop.service;

import shop.discount.DiscountStrategy;
import shop.exception.PaymentFailedException;
import shop.model.Order;


import shop.payment.PaymentMethod;
import shop.service.Bill.innerBill;


/**
 * Memproses satu pesanan dari awal sampai selesai.
 * Program ini BERJALAN BENAR, tetapi sulit diubah. Tugas Anda: membenahinya.
 */
public class CheckoutService {

    private OrderCalculator calculator;
    private InvoicePrinter printer;
    private Notifier notifier;

    public CheckoutService(OrderCalculator calculator, InvoicePrinter printer, Notifier notifier) {
        this.calculator = calculator;
        this.printer = printer;
        this.notifier = notifier;
    }

    // TODO L1  : tandai setiap kelompok baris di method ini dengan // [R1] ..., // [R2] ..., dst.
    // TODO L2  : pecah menjadi Bill, OrderCalculator, InvoicePrinter, Notifier; ganti nama menjadi CheckoutService
    // TODO L3  : hapus switch dan new; terima DiscountStrategy dan PaymentMethod dari luar
        
        // [R5]
        // Penyedia metode payment yang digunakan 
        public long checkout(Order order, DiscountStrategy discount, PaymentMethod payment) 
                throws PaymentFailedException {
            innerBill bill = calculator.calculate(order, discount);
            payment.pay(bill.total());
            printer.print(order, bill, payment.name());
            notifier.notifyPaid(order, bill.total());
            return bill.total();
        }
}
