import java.util.Scanner;

public class Controls {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Часть 1: Цикл for для чисел от 1 до 10
        System.out.println("=== Цикл for: числа от 1 до 10 ===");
        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Число: " + i);
            sum += i;  // Добавляем текущее число к сумме
        }

        System.out.println("Сумма чисел от 1 до 10: " + sum);

        // Часть 2: Цикл while для ввода строк
        System.out.println("\n=== Цикл while: ввод строк ===");
        System.out.println("Вводите строки. Для выхода введите 'exit'");

        String input;
        int stringCount = 0;

        while (true) {
            System.out.print("Введите строку: ");
            input = scanner.nextLine();

            // Проверяем, не хочет ли пользователь выйти
            if (input.equalsIgnoreCase("exit")) {
                break;  // Выход из цикла
            }

            stringCount++;  // Увеличиваем счетчик строк
            System.out.println("Вы ввели: " + input);
            System.out.println("Всего строк введено: " + stringCount);
        }

        System.out.println("\n=== Результаты ===");
        System.out.println("Сумма чисел от 1 до 10: " + sum);
        System.out.println("Количество введенных строк: " + stringCount);
        System.out.println("Программа завершена.");

        scanner.close();
    }
}