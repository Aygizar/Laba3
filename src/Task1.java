import java.util.Scanner;

public class Task1 {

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

    static void printIntArray(int[] arr) {
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }

    static void printDoubleArray(double[] arr) {
        for (double v : arr) System.out.printf("%.2f ", v);
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("Лабораторная работа 3 - Вариант 8, Задание 1");
        System.out.println("Введите первые 3 элемента каждого массива, остальные 7 сгенерируются автоматически.");
        System.out.println("Всего попыток на весь ввод: 5");
        System.out.println();

        int n = 10;
        int manualCount = 3;
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];
        double[] arr3 = new double[n];

        // Ввод первых 3 элементов Массива 1
        System.out.println("Массив 1 - введите первые 3 числа из отрезка [1;9]:");
        for (int i = 0; i < manualCount; i++) {
            arr1[i] = readInt("  arr1[" + i + "]", 1, 9);
        }
        // Генерация остальных 7 элементов Массива 1
        for (int i = manualCount; i < n; i++) {
            arr1[i] = (int)(Math.random() * 9) + 1;
        }

        System.out.println();

        // Ввод первых 3 элементов Массива 2
        System.out.println("Массив 2 - введите первые 3 числа из отрезка [1;9]:");
        for (int i = 0; i < manualCount; i++) {
            arr2[i] = readInt("  arr2[" + i + "]", 1, 9);
        }
        // Генерация остальных 7 элементов Массива 2
        for (int i = manualCount; i < n; i++) {
            arr2[i] = (int)(Math.random() * 9) + 1;
        }

        // Вычисление Массива 3
        for (int i = 0; i < n; i++) {
            arr3[i] = (double) arr1[i] / arr2[i];
        }

        // Вывод всех трёх массивов
        System.out.println();
        System.out.println("Массив 1:");
        printIntArray(arr1);

        System.out.println("Массив 2:");
        printIntArray(arr2);

        System.out.println("Массив 3 (arr1[i] / arr2[i]):");
        printDoubleArray(arr3);

        // Подсчёт целых элементов в arr3
        int countWhole = 0;
        for (double v : arr3) {
            if (v == Math.floor(v)) {
                countWhole++;
            }
        }

        System.out.println();
        System.out.println("Количество целых элементов в Массиве 3: " + countWhole);
    }
}