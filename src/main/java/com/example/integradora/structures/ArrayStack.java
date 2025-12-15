package com.example.integradora.structures;

public class ArrayStack<T> {
    private Object[] array;
    private int size;

    public ArrayStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        this.array = new Object[capacity];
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
            pop();
        }
    }

    public void push(T item) {
        if (this.isFull()) {
            throw new IllegalStateException("Stack is full");
        }
        this.array[this.size++] = item;
    }

    public T pop() {
        if (this.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        @SuppressWarnings("unchecked")
        T item = (T) this.array[--this.size];
        this.array[this.size] = null;
        return item;
    }

    public T peek() {
        if (this.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        @SuppressWarnings("unchecked")
        T item = (T) this.array[this.size - 1];
        return item;
    }

    public Object[] toArray() {
        Object[] out = new Object[this.size];
        for (int i = 0; i < this.size; i++) {
            out[i] = this.array[i];
        }
        return out;
    }

    @Override
    public String toString() {
        if (this.isEmpty()) return "[]";

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < this.size; i++) {
            sb.append(this.array[i]);
            if (i < this.size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
