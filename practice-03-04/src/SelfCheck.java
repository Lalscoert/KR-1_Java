public class SelfCheck {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        // проверка вычислений
        check("Базовая стоимость",
                equals(OrderCalculator.calculateBase(10, 1000), 10000));

        check("Применение скидки",
                equals(OrderCalculator.applyDiscount(10000, 10), 9000));

        check("Расчет НДС",
                equals(OrderCalculator.calculateVat(9000, 25), 2250));

        double base = OrderCalculator.calculateBase(10, 1000);
        double discounted = OrderCalculator.applyDiscount(base, 10);
        double total = discounted +
                OrderCalculator.calculateVat(discounted, 25);

        check("Итоговая стоимость", equals(total, 11250));

        // проверка количества
        check("Количество 1",
                OrderCalculator.isValid(1, 1000, 10));

        check("Количество 10000",
                OrderCalculator.isValid(10000, 1000, 10));

        check("Количество 0",
                !OrderCalculator.isValid(0, 1000, 10));

        check("Количество 10001",
                !OrderCalculator.isValid(10001, 1000, 10));

        check("Отрицательное количество",
                !OrderCalculator.isValid(-1, 1000, 10));

        // проверка цены
        check("Цена 0.01",
                OrderCalculator.isValid(10, 0.01, 10));

        check("Цена 5000000",
                OrderCalculator.isValid(10, 5000000, 10));

        check("Цена 5000001",
                !OrderCalculator.isValid(10, 5000001, 10));

        check("Нулевая цена",
                !OrderCalculator.isValid(10, 0, 10));

        check("Отрицательная цена",
                !OrderCalculator.isValid(10, -100, 10));

        // проверка скидки
        check("Скидка 0%",
                OrderCalculator.isValid(10, 1000, 0));

        check("Скидка 30%",
                OrderCalculator.isValid(10, 1000, 30));

        check("Скидка 31%",
                !OrderCalculator.isValid(10, 1000, 31));

        check("Отрицательная скидка",
                !OrderCalculator.isValid(10, 1000, -1));

        check("Расчет без скидки",
                equals(OrderCalculator.applyDiscount(10000, 0), 10000));

        check("Расчет с максимальной скидкой",
                equals(OrderCalculator.applyDiscount(10000, 30), 7000));

        // проверка специальных значений double
        check("Цена NaN",
                !OrderCalculator.isValid(10, Double.NaN, 10));

        check("Бесконечная цена",
                !OrderCalculator.isValid(10, Double.POSITIVE_INFINITY, 10));

        check("Скидка NaN",
                !OrderCalculator.isValid(10, 1000, Double.NaN));

        check("Бесконечная скидка",
                !OrderCalculator.isValid(10, 1000, Double.POSITIVE_INFINITY));

        System.out.println("\n========================");
        System.out.println("Успешных проверок: " + passed);
        System.out.println("Ошибок: " + failed);

        if (failed > 0) {
            System.exit(1);
        }
    }

    // сравнение вещественных чисел с учетом погрешности
    private static boolean equals(double a, double b) {
        return Math.abs(a - b) < 0.000001;
    }

    // проверка результата теста
    private static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }
}