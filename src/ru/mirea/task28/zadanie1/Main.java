package ru.mirea.task28.zadanie1;

import java.util.HashSet;
import java.util.TreeSet;

// Преобразование HashSet в TreeSet
public class Main {
    public static void main(String[] args) {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("orange");
        hashSet.add("apple");
        hashSet.add("pear");
        hashSet.add("banana");
        hashSet.add("cherry");
        hashSet.add("apple"); // повтор - в Set не добавится

        System.out.println("HashSet (порядок не гарантирован): " + hashSet);

        // конструктор TreeSet принимает любую коллекцию и копирует её элементы
        TreeSet<String> treeSet = new TreeSet<>(hashSet);

        System.out.println("TreeSet (элементы отсортированы): " + treeSet);
        System.out.println("Первый элемент: " + treeSet.first());
        System.out.println("Последний элемент: " + treeSet.last());
    }
}