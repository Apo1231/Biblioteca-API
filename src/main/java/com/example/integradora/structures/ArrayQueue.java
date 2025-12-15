package com.example.integradora.structures;

public class ArrayQueue<T> {
    private Object[] array;
    private int front;
    private int rear;
    private int size;

    public ArrayQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        this.array = new Object[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isFull() {
        return this.size == this.array.length;
    }

    public int size() {
        return this.size;
    }

    public int capacity() {
        return this.array.length;
    }

    public void clear() {
        while (!isEmpty()) {
            dequeue();
        }
    }

    public void enqueue(T item) {
        if (this.isFull()) {
            throw new IllegalStateException("Queue is full");
        }
        this.rear = (this.rear + 1) % this.array.length;
        this.array[this.rear] = item;
        this.size++;
    }

    public T dequeue() {
        if (this.isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        @SuppressWarnings("unchecked")
        T item = (T) this.array[this.front];
        this.array[this.front] = null;
        this.front = (this.front + 1) % this.array.length;
        this.size--;
        return item;
    }

    public T peek() {
        if (this.isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        @SuppressWarnings("unchecked")
        T item = (T) this.array[this.front];
        return item;
    }

    // Para "ver" la cola sin destruirla (útil para GET reservations)
    public Object[] toArray() {
        Object[] out = new Object[this.size];
        for (int i = 0; i < this.size; i++) {
            out[i] = this.array[(this.front + i) % this.array.length];
        }
        return out;
    }

    // Acceso por posición lógica (0 = frente)
    public T getAt(int index) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        @SuppressWarnings("unchecked")
        T item = (T) this.array[(this.front + index) % this.array.length];
        return item;
    }

    @Override
    public String toString() {
        if (this.isEmpty()) return "[]";

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < this.size; i++) {
            sb.append(this.array[(this.front + i) % this.array.length]);
            if (i < this.size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
