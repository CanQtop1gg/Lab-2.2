package model;

public class UserSubscription extends Subscription {

    public UserSubscription(String name, double basePrice, String tariff) {
        super(name, basePrice, tariff);
    }

    @Override
    public double calculateBillingPrice() {
        return getBasePrice() * getTariffMultiplier();
    }

    @Override
    public double calculateBillingPrice(PromoCode promo) {
        double price = calculateBillingPrice();
        if (promo != null) {
            price = promo.apply(price);
            System.out.println("[Promo] Применён промокод: '" + promo.getCode()
                    + "', скидка " + (promo.getDiscountPercent() * 100) + "%");
        }
        return price;
    }
}