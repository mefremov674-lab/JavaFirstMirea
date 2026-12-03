package ru.mirea.task28.zadanie3;

// Хеш-таблица, в которой ключи - вещественные числа (double), значения - строки.
public class DoubleHashtab {
    private static class Node {
        private final double key;
        private String value;
        private Node next;

        private Node(double key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int size;
    private final Node[] table;

    public DoubleHashtab(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Размер таблицы должен быть больше нуля");
        }
        this.size = size;
        table = new Node[size];
    }

    public int hash(double key) {
        long scaled = (long) (Math.abs(key) * 1000);
        return (int) (scaled % size);
    }

    // добавление; если ключ уже есть - значение заменяется
    public void put(double key, String value) {
        checkKey(key);
        int index = hash(key);
        Node current = table[index];
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = table[index];
        table[index] = newNode;
    }

    // поиск: значение или null, если ключа нет
    public String get(double key) {
        checkKey(key);
        Node current = table[hash(key)];
        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    // удаление: true - удалили, false - ключа не было
    public boolean remove(double key) {
        checkKey(key);
        int index = hash(key);
        Node current = table[index];
        Node previous = null;
        while (current != null) {
            if (current.key == key) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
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
                System.out.print(" -> " + current.key + "=" + current.value);
                current = current.next;
            }
            System.out.println();
        }
    }

    private void checkKey(double key) {
        if (Double.isNaN(key)) {
            throw new IllegalArgumentException("Ключ не может быть NaN");
        }
    }
}