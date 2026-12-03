package ru.mirea.task27.zadanie1;

public class Main {
    public static void main(String[] args) {
        Hashtab dict = new Hashtab(5);
        dict.hashtabAdd("one", 1);
        dict.hashtabAdd("two", 2);
        dict.hashtabAdd("three", 3);

        System.out.println("Хеш ключа one: " + dict.hashtabHash("one"));
        System.out.println("Поиск two: " + dict.hashtabLookup("two"));
        System.out.println("Поиск four: " + dict.hashtabLookup("four"));
        System.out.println("Удаление one: " + dict.hashtabDelete("one"));
        System.out.println("Поиск one после удаления: " + dict.hashtabLookup("one"));
        dict.print();
    }
}