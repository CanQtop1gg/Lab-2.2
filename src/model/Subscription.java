package model;

public abstract class Subscription {
    private final String name;
    private double basePrice;
    private String tariff;

    public Subscription(String name, double basePrice, String tariff) {
        this.name = name;
        setBasePrice(basePrice);
        setTariff(tariff);
    }

    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public String getTariff() { return tariff; }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            System.out.println("Предупреждение: базовая цена не может быть <= 0. Установлено минимальное значение 100.0");
            this.basePrice = 100.0;
        } else {
            this.basePrice = basePrice;
        }
    }

    public void setTariff(String tariff) {
        this.tariff = tariff;
    }

    public abstract double calculateBillingPrice();

    // Базовая реализация — промокод игнорируется (наследники переопределяют)
    public double calculateBillingPrice(PromoCode promo) {
        return calculateBillingPrice();
    }

    protected double getTariffMultiplier() {
        return switch (tariff) {
            case "City" -> {
                System.out.println("[Admin] Тариф: Городской (0%)");
                yield 1.0;
            }
            case "Mountain" -> {
                System.out.println("[Admin] Тариф: Горный (+30%)");
                yield 1.3;
            }
            case "Electro" -> {
                System.out.println("[Admin] Тариф: Электро (+80%)");
                yield 1.8;
            }
            default -> {
                System.out.println("[Admin] Неизвестный тариф: '" + tariff + "'. Используется коэффициент 1.0");
                yield 1.0;
            }
        };
    }
}