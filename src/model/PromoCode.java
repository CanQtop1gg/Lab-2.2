package model;

public class PromoCode {
    private final String code;
    private final double discountPercent; // от 0.0 до 1.0

    public PromoCode(String code, double discountPercent) {
        this.code = code;
        if (discountPercent < 0 || discountPercent > 1) {
            System.out.println("Неправильная скидка: " + discountPercent
                    + ". Установлено 0.1 (10%)");
            this.discountPercent = 0.1;
        } else {
            this.discountPercent = discountPercent;
        }
    }

    public String getCode() { return code; }
    public double getDiscountPercent() { return discountPercent; }

    // Применяет скидку к цене
    public double apply(double price) {
        return price * (1 - discountPercent);
    }

    @Override
    public String toString() {
        return "PromoCode{code='" + code + "', discount="
                + (discountPercent * 100) + "%}";
    }
}