package ru.mirea.task27.zadanie1;

public class Hashtab {
    public static class Node {
        private final String key;
        private int value;
        private Node next;

        public Node(String key, int value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() {
            return key;
        }

        public int getValue() {
            return value;
        }

        @Override
        public String toString() {
            return key + "=" + value;
        }
    }

    private final int size; // количество ячеек таблицы
    private Node[] table;   // сами ячейки

    public Hashtab(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Размер таблицы должен быть больше нуля");
        }
        this.size = size;
        hashtabInit();
    }

    public int hashtabHash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = (h * 31 + key.charAt(i)) % size;
        }
        return h;
    }

    public void hashtabInit() {
        table = new Node[size];
    }

    public void hashtabAdd(String key, int value) {
        if (key == null) {
            throw new IllegalArgumentException("Ключ не может быть null");
        }
        Node node = hashtabLookup(key);
        if (node != null) {
            node.value = value;
            return;
        }
        int index = hashtabHash(key);
        Node newNode = new Node(key, value);
        newNode.next = table[index]; // вставляем в начало цепочки
        table[index] = newNode;
    }

    public Node hashtabLookup(String key) {
        if (key == null) {
            return null;
        }
        Node current = table[hashtabHash(key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        if (key == null) {
            return false;
        }
        int index = hashtabHash(key);
        Node current = table[index];
        Node previous = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    table[index] = current.next; // удаляем первый в цепочке
                } else {
                    previous.next = current.next; // "перепрыгиваем" удаляемый
                }
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            System.out.print("[" + i + "]");
            Node current = table[i];
            while (current != null) {
                System.out.print(" -> " + current);
                current = current.next;
            }
            System.out.println();
        }
    }
}