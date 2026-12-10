package billing;

import model.Subscription;
import service.NotificationService;

public class Billing {
    // Поле типа интерфейса (Dependency Injection)
    private final NotificationService notificationService;

    // Глобальная статистика
    private static int totalSubscribersCount = 0;
    private static double totalRevenue = 0.0;

    // Конструктор принимает реализацию интерфейса извне
    public Billing(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // Метод обработки оплаты
    public void processPayment(Subscription sub, String contact, double finalPrice) {
        if (finalPrice <= 0) {
            System.out.println("⚠ Ошибка: сумма оплаты должна быть > 0");
            return;
        }

        // Регистрируем оплату в глобальной статистике
        totalSubscribersCount++;
        totalRevenue += finalPrice;

        String message = String.format("Оплата принята: %.2f руб. Подписка: %s", finalPrice, sub.getName());

        // Проверка и отправка уведомления
        if (contact != null && !contact.isEmpty()) {
            if (validateContact(contact)) {
                notificationService.sendNotification(message, contact);
            } else {
                System.out.println("⚠ Некорректный контакт: '" + contact + "'. Уведомление не отправлено.");
            }
        } else {
            System.out.println("⚠ Контакт не указан. Уведомление не отправлено.");
        }
    }

    // Приватный метод валидации контакта
    private boolean validateContact(String contact) {
        // Проверка на Email
        if (contact.contains("@") && contact.contains(".")) {
            return true;
        }
        // Проверка на SMS
        if ((contact.startsWith("+7") || contact.startsWith("8")) && contact.length() >= 11) {
            return true;
        }
        return false;
    }

    // Геттеры для статистики
    public static int getTotalSubscribersCount() {
        return totalSubscribersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // Вывод итогового отчёта
    public static void printGlobalStats() {
        System.out.println("==========================================");
        System.out.println("             ОТЧЁТ СИСТЕМЫ");
        System.out.println("==========================================");
        System.out.printf("Всего подписок: %d%n", totalSubscribersCount);
        System.out.printf("Суммарная выручка: %.2f руб.%n", totalRevenue);
        System.out.println("==========================================");
    }
}