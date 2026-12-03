package ru.mirea.task23.zadanie1;

public class QueueTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue();

        check("пустая очередь", queue.isEmpty(), true);

        for (int i = 0; i <= 3; i++) {
            queue.enqueue(i);
        }
        check("size = 4", queue.size(), 4);
        check("element = 0", queue.element(), 0);

        for (int i = 0; i < 3; i++) {
            check("dequeue = " + i, queue.dequeue(), i);
        }

        for (int i = 4; i <= 8; i++) {
            queue.enqueue(i);
        }
        check("size = 6", queue.size(), 6);

        for (int i = 3; i <= 8; i++) {
            check("dequeue = " + i, queue.dequeue(), i);
        }
        check("снова пустая", queue.isEmpty(), true);

        try {
            queue.dequeue();
            check("dequeue пустой очереди", false, true);
        } catch (IllegalStateException e) {
            check("dequeue пустой очереди -> " + e.getMessage(), true, true);
        }

        try {
            queue.element();
            check("element пустой очереди", false, true);
        } catch (IllegalStateException e) {
            check("element пустой очереди -> " + e.getMessage(), true, true);
        }

        try {
            queue.enqueue(null);
            check("enqueue(null)", false, true);
        } catch (IllegalArgumentException e) {
            check("enqueue(null) -> " + e.getMessage(), true, true);
        }

        queue.enqueue("a");
        queue.enqueue("b");
        queue.clear();
        check("после clear размер 0", queue.size(), 0);
        queue.enqueue("c");
        check("после clear очередь работает", queue.element(), "c");

        System.out.println("Пройдено: " + passed + ", провалено: " + failed);
    }

    private static void check(String name, Object actual, Object expected) {
        if (actual.equals(expected)) {
            passed++;
            System.out.println("OK   " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name + " (получено " + actual + ", ожидалось " + expected + ")");
        }
    }
}