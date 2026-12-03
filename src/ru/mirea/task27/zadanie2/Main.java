package ru.mirea.task27.zadanie2;

import ru.mirea.task27.zadanie1.Hashtab;

// Словарь из 10 элементов с разными ключами
public class Main {
    public static void main(String[] args) {
        Hashtab dict = new Hashtab(7); // ячеек меньше, чем элементов - будут цепочки

        String[] keys = {"apple", "banana", "cherry", "grape", "lemon",
                "mango", "orange", "peach", "pear", "plum"};
        for (int i = 0; i < keys.length; i++) {
            dict.hashtabAdd(keys[i], (i + 1) * 10);
        }

        System.out.println("Словарь из " + keys.length + " элементов:");
        dict.print();
    }
}