package ru.mirea.task23.zadanie1;

// Циклическая очередь на массиве.
// Инвариант:
//   0 <= size <= elements.length
//   0 <= head < elements.length
//   элементы очереди лежат в elements[(head + i) % elements.length], i = 0..size-1, и они != null
public class ArrayQueue {
    private Object[] elements = new Object[5];
    private int head = 0; // индекс первого элемента
    private int size = 0; // сколько элементов в очереди

    // Pre: element != null
    // Post: size' = size + 1 && элемент добавлен в конец && остальные не изменились
    public void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент не может быть null");
        }
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
        size++;
    }

    // Pre: size > 0
    // Post: R = первый элемент && очередь не изменилась
    public Object element() {
        checkNotEmpty();
        return elements[head];
    }

    // Pre: size > 0
    // Post: R = первый элемент && size' = size - 1 && первый элемент удалён
    public Object dequeue() {
        checkNotEmpty();
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    // Pre: true
    // Post: R = size && очередь не изменилась
    public int size() {
        return size;
    }

    // Pre: true
    // Post: R = (size == 0) && очередь не изменилась
    public boolean isEmpty() {
        return size == 0;
    }

    // Pre: true
    // Post: size' = 0
    public void clear() {
        elements = new Object[5];
        head = 0;
        size = 0;
    }

    // если места не хватает - создаём массив вдвое больше и переносим элементы в начало
    private void ensureCapacity(int capacity) {
        if (capacity <= elements.length) {
            return;
        }
        Object[] newElements = new Object[2 * capacity];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }
        elements = newElements;
        head = 0;
    }

    private void checkNotEmpty() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
    }
}