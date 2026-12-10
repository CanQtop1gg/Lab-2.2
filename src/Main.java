import model.UserSubscription;
import model.CorporateSubscription;
import model.PromoCode;
import billing.Billing;
import service.impl.SmsNotification;
import service.impl.EmailNotification;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Тест 1: SMS + UserSubscription ===");
        Billing smsBilling = new Billing(new SmsNotification());

        UserSubscription userSub = new UserSubscription("Годовой доступ", 500.0, "City");
        PromoCode summerPromo = new PromoCode("SUMMER20", 0.10); // ← создаём объект
        double userPrice = userSub.calculateBillingPrice(summerPromo);
        smsBilling.processPayment(userSub, "+79001234567", userPrice);

        System.out.println("\n=== Тест 2: Email + CorporateSubscription (5 лицензий) ===");
        Billing emailBilling = new Billing(new EmailNotification());

        CorporateSubscription corpSub = new CorporateSubscription("Корпоративный пакет", 800.0, "Mountain", 5);
        PromoCode corpPromo = new PromoCode("CORP10", 0.10); // ← создаём объект
        double corpPrice = corpSub.calculateBillingPrice(corpPromo);
        emailBilling.processPayment(corpSub, "admin@company.com", corpPrice);

        System.out.println("\n=== Тест 3: Валидация некорректных данных ===");
        UserSubscription invalidSub = new UserSubscription("Тест", -50.0, "Unknown");
        double invalidPrice = invalidSub.calculateBillingPrice(); // без промокода
        smsBilling.processPayment(invalidSub, "invalid-contact", invalidPrice);

        System.out.println("\n=== Тест 4: Corporate с промокодом ===");
        CorporateSubscription corpSub2 = new CorporateSubscription("Стартап", 300.0, "Electro", 3);
        PromoCode discountPromo = new PromoCode("DISCOUNT", 0.15);
        double corpPrice2 = corpSub2.calculateBillingPrice(discountPromo);
        emailBilling.processPayment(corpSub2, "startup@tech.io", corpPrice2);

        System.out.println("\n=== Итоговая статистика ===");
        Billing.printGlobalStats();
    }
}