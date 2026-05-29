import java.util.Scanner;

public class Task2 {

    static Scanner scanner = new Scanner(System.in);
    static int attempts = 5;

    static int readInt(String prompt, int min, int max) {
        while (attempts > 0) {
            System.out.print(prompt + " [" + min + ";" + max + "] (осталось попыток: " + attempts + "): ");
            String input = scanner.nextLine().trim();

            if (!input.matches("-?\\d+")) {
                System.out.println("Ошибка: нужно ввести число, а не буквы или символы!");
                attempts--;
                if (attempts == 0) {
                    System.out.println("Все 5 попыток исчерпаны. Программа завершается.");
                    System.exit(0);
                }
                continue;
            }

            int value = Integer.parseInt(input);

            if (value < min || value > max) {
                System.out.println("Ошибка: число должно быть от " + min + " до " + max + "!");
                attempts--;
                if (attempts == 0) {
                    System.out.println("Все 5 попыток исчерпаны. Программа завершается.");
                    System.exit(0);
                }
            } else {
                return value;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Лабораторная работа 3 - Вариант 8, Задание 2");
        System.out.println("Введите 1 число, остальные 3 сгенерируются автоматически.");
        System.out.println("Всего попыток на весь ввод: 5");
        System.out.println();

        int n = 4;
        int[] arr = new int[n];

        // Ручной ввод первого числа
        arr[0] = readInt("arr[0]", 10, 99);

        // Генерация остальных 3 элементов
        for (int i = 1; i < n; i++) {
            arr[i] = (int)(Math.random() * 90) + 10;
        }

        // Вывод массива в строку
        System.out.println();
        System.out.print("Массив: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
        System.out.println();

        // Проверка строгого возрастания
        boolean isAscending = true;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] >= arr[i + 1]) {
                isAscending = false;
                break;
            }
        }

        if (isAscending) {
            System.out.println("Массив является строго возрастающей последовательностью.");
        } else {
            System.out.println("Массив не является строго возрастающей последовательностью.");
        }
    }
}