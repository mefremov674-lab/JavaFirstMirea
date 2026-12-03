package ru.mirea.task22.zadanie1;

public class NumberStack {
    private final double[] arr; // элементы стека
    private int top;            // индекс вершины, -1 = стек пуст
    private final int capacity; // максимальный размер

    public NumberStack(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Размер стека должен быть больше нуля");
        }
        arr = new double[size];
        capacity = size;
        top = -1;
    }

    public void push(double x) {
        if (isFull()) {
            throw new IllegalStateException("Переполнение стека");
        }
        arr[++top] = x;
    }

    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        return arr[top--];
    }

    public double peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить PEEK для пустого стека");
        }
        return arr[top];
    }

    public int getSize() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }
}