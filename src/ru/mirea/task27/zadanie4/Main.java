package ru.mirea.task27.zadanie4;

import java.util.Random;
import java.util.TreeSet;

// Очередь с приоритетом на основе Set (TreeSet).
public class Main {
    public static void main(String[] args) {
        TreeSet<Integer> queue = new TreeSet<>();
        Random random = new Random();

        // Set не хранит повторы, поэтому добавляем, пока не наберётся 10 разных чисел
        while (queue.size() < 10) {
            int priority = random.nextInt(100);
            if (queue.add(priority)) {
                System.out.println("Добавлен элемент: " + priority);
            }
        }
        System.out.println("Очередь (отсортирована по приоритету): " + queue);

        System.out.println("Извлекаем 4 элемента с наивысшим приоритетом:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Извлечён: " + queue.pollFirst()); // взять и удалить первый
        }
        System.out.println("Осталось в очереди: " + queue + " (элементов: " + queue.size() + ")");
    }
}