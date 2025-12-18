import java.util.Scanner;
import java.io.*;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Вычисление факториала ===");

        try {
            // Запрос числа у пользователя
            System.out.print("Введите целое неотрицательное число: ");
            int number = scanner.nextInt();

            // Проверка на отрицательное число
            if (number < 0) {
                System.out.println("Ошибка: факториал отрицательного числа не определен!");
                return;
            }

            // Вычисление факториала
            long factorial = 1;  // Используем long для больших значений

            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            // Особый случай: факториал 0 равен 1
            if (number == 0) {
                factorial = 1;
            }

            // Вывод результата в консоль
            System.out.println(number + "! = " + factorial);

            // Сохранение результата в файл
            try (PrintWriter writer = new PrintWriter("factorial.txt")) {
                writer.println("=== Результат вычисления факториала ===");
                writer.println("Введенное число: " + number);
                writer.println("Факториал: " + number + "! = " + factorial);
                writer.println("Дата вычисления: " + new java.util.Date());

                System.out.println("Результат сохранен в файл factorial.txt");

            } catch (FileNotFoundException e) {
                System.out.println("Ошибка при создании файла: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Ошибка: введите целое число!");
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
