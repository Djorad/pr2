import java.util.Scanner;
import java.io.*;

public class Basics {
    public static void main(String[] args) {
        // Задание 1: Объявление и инициализация переменных
        System.out.println("=== Задание 1: Работа с переменными ===");

        int age = 20;                      // Возраст
        double height = 175.5;             // Рост в сантиметрах
        String name = "Иван Иванов";       // Имя
        boolean isStudent = true;          // Статус студента

        // Вывод значений переменных
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age + " лет");
        System.out.println("Рост: " + height + " см");
        System.out.println("Студент: " + isStudent);

        // Задание 2: Арифметические операции
        System.out.println("\n=== Задание 2: Арифметические операции ===");

        // Создаем дополнительные переменные для операций
        int number1 = 15;
        int number2 = 4;
        double number3 = 10.5;
        double number4 = 2.5;

        // Операции с целыми числами
        int sumInt = number1 + number2;
        int diffInt = number1 - number2;
        int multInt = number1 * number2;
        int divInt = number1 / number2;        // Целочисленное деление
        int modInt = number1 % number2;        // Остаток от деления

        // Операции с вещественными числами
        double sumDouble = number3 + number4;
        double diffDouble = number3 - number4;
        double multDouble = number3 * number4;
        double divDouble = number3 / number4;

        System.out.println("Целочисленные операции:");
        System.out.println(number1 + " + " + number2 + " = " + sumInt);
        System.out.println(number1 + " - " + number2 + " = " + diffInt);
        System.out.println(number1 + " * " + number2 + " = " + multInt);
        System.out.println(number1 + " / " + number2 + " = " + divInt);
        System.out.println(number1 + " % " + number2 + " = " + modInt);

        System.out.println("\nОперации с вещественными числами:");
        System.out.println(number3 + " + " + number4 + " = " + sumDouble);
        System.out.println(number3 + " - " + number4 + " = " + diffDouble);
        System.out.println(number3 + " * " + number4 + " = " + multDouble);
        System.out.println(number3 + " / " + number4 + " = " + divDouble);

        // Задание 3: Работа со строками
        System.out.println("\n=== Задание 3: Работа со строками ===");

        String firstName = "Иван";
        String lastName = "Иванов";
        String fullName = "Иван Иванов";
        String language1 = "Java";
        String language2 = "java";
        String language3 = "Java";

        // Конкатенация строк
        String concatenatedName = firstName + " " + lastName;
        System.out.println("Конкатенация имени и фамилии: " + concatenatedName);

        // Длина строки
        System.out.println("Длина строки \"" + fullName + "\": " + fullName.length() + " символов");

        // Сравнение строк
        System.out.println("\nСравнение строк \"" + language1 + "\" и \"" + language2 + "\":");
        System.out.println("equals(): " + language1.equals(language2));          // С учетом регистра
        System.out.println("equalsIgnoreCase(): " + language1.equalsIgnoreCase(language2)); // Без учета регистра

        System.out.println("\nСравнение строк \"" + language1 + "\" и \"" + language3 + "\":");
        System.out.println("equals(): " + language1.equals(language3));

        // Задание 4: Ввод данных с консоли
        System.out.println("\n=== Задание 4: Ввод данных с консоли ===");

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введите первое число (int): ");
            int userNum1 = scanner.nextInt();

            System.out.print("Введите второе число (int): ");
            int userNum2 = scanner.nextInt();

            // Проверка деления на ноль
            if (userNum2 == 0) {
                System.out.println("Ошибка: деление на ноль!");
            } else {
                // Выполнение операций
                int userSum = userNum1 + userNum2;
                int userDiff = userNum1 - userNum2;
                int userMult = userNum1 * userNum2;
                int userDiv = userNum1 / userNum2;
                int userMod = userNum1 % userNum2;

                // Вывод результатов в консоль
                System.out.println("\nРезультаты операций:");
                System.out.println(userNum1 + " + " + userNum2 + " = " + userSum);
                System.out.println(userNum1 + " - " + userNum2 + " = " + userDiff);
                System.out.println(userNum1 + " * " + userNum2 + " = " + userMult);
                System.out.println(userNum1 + " / " + userNum2 + " = " + userDiv);
                System.out.println(userNum1 + " % " + userNum2 + " = " + userMod);

                // Запись результатов в файл
                try (PrintWriter writer = new PrintWriter("basics_output.txt")) {
                    writer.println("=== Результаты арифметических операций ===");
                    writer.println("Число 1: " + userNum1);
                    writer.println("Число 2: " + userNum2);
                    writer.println("Сумма: " + userSum);
                    writer.println("Разность: " + userDiff);
                    writer.println("Произведение: " + userMult);
                    writer.println("Частное: " + userDiv);
                    writer.println("Остаток от деления: " + userMod);
                    writer.println("Дата: " + new java.util.Date());

                    System.out.println("\nРезультаты сохранены в файл basics_output.txt");
                } catch (FileNotFoundException e) {
                    System.out.println("Ошибка при создании файла: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Ошибка ввода: введите целое число!");
            e.printStackTrace();
        } finally {
            scanner.close();
        }

        // Задание 5: Побитовые операции
        System.out.println("\n=== Задание 5: Побитовые операции ===");

        int a = 109;
        int b = 17;

        // Сложение в двоичной системе
        int sumBinary = a + b;
        System.out.println("Сложение 109 + 17:");
        System.out.println("109 в двоичной системе: " + Integer.toBinaryString(a));
        System.out.println("17 в двоичной системе:  " + Integer.toBinaryString(b));
        System.out.println("Сумма (126) в двоичной системе: " + Integer.toBinaryString(sumBinary));
        System.out.println("Проверка: 109 + 17 = " + sumBinary);

        // Обратное число (побитовое НЕ)
        int randomNumber = 42;  // произвольное двузначное число
        int bitwiseNot = ~randomNumber;
        System.out.println("\nПобитовое НЕ для числа " + randomNumber + ":");
        System.out.println(randomNumber + " в двоичной системе: " + Integer.toBinaryString(randomNumber));
        System.out.println("~" + randomNumber + " = " + bitwiseNot);
        System.out.println("~" + randomNumber + " в двоичной системе: " + Integer.toBinaryString(bitwiseNot));

        // Возведение в степень
        int base = 5;
        int power = 3;
        int resultPower = (int) Math.pow(base, power);
        System.out.println("\nВозведение в степень:");
        System.out.println(base + "^3 = " + resultPower);
    }
}