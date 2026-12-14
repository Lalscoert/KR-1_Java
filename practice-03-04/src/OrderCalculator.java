import java.util.Scanner;

public class OrderCalculator {

    private static final int MAX_QUANTITY = 10000;
    private static final double MAX_PRICE = 5000000;
    private static final double MAX_DISCOUNT = 30;
    private static final double VAT_RATE = 25;

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("=== КАЛЬКУЛЯТОР ЗАКАЗА ===");

            System.out.print("Количество товара: ");
            int quantity = Integer.parseInt(readInput(scanner));

            System.out.print("Цена за единицу: ");
            double price = Double.parseDouble(
                    readInput(scanner).replace(',', '.'));

            System.out.print("Скидка (%): ");
            double discount = Double.parseDouble(
                    readInput(scanner).replace(',', '.'));

            // проверяем входные данные
            if (!isValid(quantity, price, discount)) {
                System.out.println("Ошибка: недопустимые параметры заказа.");
                System.out.println("Количество: от 1 до 10000");
                System.out.println("Цена: больше 0 и не более 5000000");
                System.out.println("Скидка: от 0 до 30%");
                return;
            }

            // рассчитываем стоимость заказа
            double base = calculateBase(quantity, price);
            double afterDiscount = applyDiscount(base, discount);
            double discountAmount = base - afterDiscount;
            double vat = calculateVat(afterDiscount, VAT_RATE);
            double total = afterDiscount + vat;

            // выводим результаты расчёта
            System.out.println("\n=== РЕЗУЛЬТАТ ===");

            System.out.printf("Базовая стоимость: %.2f руб.%n", base);
            System.out.printf("Размер скидки: %.2f руб.%n", discountAmount);
            System.out.printf("Стоимость после скидки: %.2f руб.%n", afterDiscount);
            System.out.printf("Ставка НДС: %.0f%%%n", VAT_RATE);
            System.out.printf("Сумма НДС: %.2f руб.%n", vat);
            System.out.printf("Итоговая стоимость: %.2f руб.%n", total);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: необходимо вводить числа.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // чтение входных данных
    private static String readInput(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            throw new IllegalArgumentException("Отсутствуют входные данные.");
        }

        return scanner.nextLine().trim();
    }

    // проверка допустимых диапазонов
    public static boolean isValid(int quantity, double price,
                                  double discount) {

        return quantity > 0 && quantity <= MAX_QUANTITY
                && Double.isFinite(price)
                && price > 0 && price <= MAX_PRICE
                && Double.isFinite(discount)
                && discount >= 0 && discount <= MAX_DISCOUNT;
    }

    // вычисление базовой стоимости
    public static double calculateBase(int quantity, double price) {
        return quantity * price;
    }

    // применение процентной скидки
    public static double applyDiscount(double base, double discount) {
        return base * (1 - discount / 100);
    }

    // вычисление ндс
    public static double calculateVat(double amount, double rate) {
        return amount * rate / 100;
    }
}
