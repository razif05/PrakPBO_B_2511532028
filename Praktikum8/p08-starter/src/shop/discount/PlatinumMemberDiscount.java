package shop.discount;

public class PlatinumMemberDiscount implements DiscountStrategy {

    private final int percent = 20;

    @Override 
    public long discountFor(long subtotal) {
        return subtotal * percent / 100;
    }

}
