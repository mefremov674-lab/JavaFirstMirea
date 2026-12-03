package ru.mirea.task27.zadanie3;

import ru.mirea.task27.zadanie1.Hashtab;

import java.util.Scanner;

// Поиск элемента по ключу и удаление элемента
public class Main {
    public static void main(String[] args) {
        Hashtab dict = new Hashtab(7);
        String[] keys = {"apple", "banana", "cherry", "grape", "lemon",
                "mango", "orange", "peach", "pear", "plum"};
        for (int i = 0; i < keys.length; i++) {
            dict.hashtabAdd(keys[i], (i + 1) * 10);
        }
        dict.print();

        Scanner sc = new Scanner(System.in);

        System.out.print("Введите ключ для поиска: ");
        String key = sc.nextLine().trim();
        Hashtab.Node node = dict.hashtabLookup(key);
        if (node != null) {
            System.out.println("Найдено: ключ " + node.getKey() + ", значение " + node.getValue());
        } else {
            System.out.println("Ключ " + key + " не найден");
        }

        System.out.print("Введите ключ для удаления: ");
        key = sc.nextLine().trim();
        if (dict.hashtabDelete(key)) {
            System.out.println("Элемент " + key + " удалён");
        } else {
            System.out.println("Ключ " + key + " не найден, удалять нечего");
        }

        System.out.println("Таблица после удаления:");
        dict.print();
        System.out.println("Повторный поиск " + key + ": " + dict.hashtabLookup(key));
    }
}