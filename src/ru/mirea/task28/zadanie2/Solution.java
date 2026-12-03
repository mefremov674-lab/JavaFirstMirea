package ru.mirea.task28.zadanie2;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Пётр");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Анна");
        map.put("Кузнецов", "Иван");
        map.put("Попов", "Мария");
        map.put("Васильев", "Анна");
        map.put("Соколов", "Олег");
        map.put("Михайлов", "Мария");
        map.put("Новиков", "Сергей");
        return map;
    }

    public static int getSameFirstNameCount(Map<String, String> map, String name) {
        int count = 0;
        for (String firstName : map.values()) {
            if (firstName.equals(name)) {
                count++;
            }
        }
        return count;
    }

    // (фамилия - это ключ, а ключи в Map не повторяются, поэтому ответ 0 или 1)
    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        int count = 0;
        for (String key : map.keySet()) {
            if (key.equals(lastName)) {
                count++;
            }
        }
        return count;
    }
}