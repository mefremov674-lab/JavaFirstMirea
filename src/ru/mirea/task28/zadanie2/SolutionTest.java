package ru.mirea.task28.zadanie2;

import java.util.HashMap;

// Проверка класса Solution
public class SolutionTest {
    public static void main(String[] args) {
        HashMap<String, String> map = Solution.createMap();
        System.out.println("Записей в Map: " + map.size());
        System.out.println(map);

        System.out.println("Людей с именем Иван: " + Solution.getSameFirstNameCount(map, "Иван"));
        System.out.println("Людей с именем Анна: " + Solution.getSameFirstNameCount(map, "Анна"));
        System.out.println("Людей с именем Мария: " + Solution.getSameFirstNameCount(map, "Мария"));
        System.out.println("Людей с именем Олег: " + Solution.getSameFirstNameCount(map, "Олег"));
        System.out.println("Людей с именем Денис: " + Solution.getSameFirstNameCount(map, "Денис"));

        System.out.println("Людей с фамилией Иванов: " + Solution.getSameLastNameCount(map, "Иванов"));
        System.out.println("Людей с фамилией Орлов: " + Solution.getSameLastNameCount(map, "Орлов"));
    }
}