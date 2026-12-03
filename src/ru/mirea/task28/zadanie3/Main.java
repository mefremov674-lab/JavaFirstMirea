package ru.mirea.task28.zadanie3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DoubleHashtab table = new DoubleHashtab(7);
        table.put(3.14, "число пи");
        table.put(2.718, "число e");
        table.put(1.414, "корень из 2");
        table.put(9.81, "ускорение свободного падения");
        table.put(0.5, "половина");
        table.put(-1.5, "минус полтора");
        table.put(36.6, "температура тела");

        System.out.println("Таблица:");
        table.print();

        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите ключ для поиска (например 3.14): ");
            double key = Double.parseDouble(sc.nextLine().trim());
            String value = table.get(key);
            if (value != null) {
                System.out.println("Найдено: " + key + " = " + value);
            } else {
                System.out.println("Ключ " + key + " не найден");
            }

            System.out.print("Введите ключ для удаления: ");
            key = Double.parseDouble(sc.nextLine().trim());
            if (table.remove(key)) {
                System.out.println("Ключ " + key + " удалён");
            } else {
                System.out.println("Ключ " + key + " не найден");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно ввести число через точку, например 3.14");
        }

        System.out.println("Таблица после удаления:");
        table.print();
    }
}