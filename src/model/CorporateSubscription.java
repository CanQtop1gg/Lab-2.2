package model;

public class CorporateSubscription extends Subscription {
    private final int activeLicensesCount;

    public CorporateSubscription(String name, double basePrice, String tariff, int activeLicensesCount) {
        super(name, basePrice, tariff);
        if (activeLicensesCount < 1) {
            System.out.println("Предупреждение: количество лицензий не может быть < 1. Установлено 1.");
            this.activeLicensesCount = 1;
        } else {
            this.activeLicensesCount = activeLicensesCount;
        }
    }

    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }

    @Override
    public double calculateBillingPrice() {
        return getBasePrice() * getTariffMultiplier() * activeLicensesCount;
    }

    @Override
    public double calculateBillingPrice(PromoCode promo) {
        System.out.println("[Promo] Корпоративным клиентам промокоды не применяются.");
        return calculateBillingPrice(); // игнорируем промокод
    }
}