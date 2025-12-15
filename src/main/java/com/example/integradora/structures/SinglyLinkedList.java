package com.example.integradora.structures;

public class SinglyLinkedList<T> {
    private Node head;
    private Node tail;
    private int size;

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public interface Matcher<E> {
        boolean matches(E item);
    }

    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

    public void addFirst(T item) {
        Node n = new Node(item);
        n.next = head;
        head = n;
        if (tail == null) tail = n;
        size++;
    }

    public void addLast(T item) {
        Node n = new Node(item);
        if (head == null) {
            head = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public T removeFirst() {
        if (head == null) {
            throw new IllegalStateException("lista vacia");
        }
        T data = head.data;
        head = head.next;
        size--;
        if (size == 0) tail = null;
        return data;
    }

    public T removeLast() {
        if (head == null) {
            throw new IllegalStateException("lista vacia");
        }
        if (head.next == null) {
            T data = head.data;
            head = null;
            tail = null;
            size = 0;
            return data;
        }

        Node prev = head;
        while (prev.next.next != null) {
            prev = prev.next;
        }
        T data = prev.next.data;
        prev.next = null;
        tail = prev;
        size--;
        return data;
    }

    public T get(int index) {
        checkIndex(index);
        Node cur = head;
        for (int i = 0; i < index; i++) cur = cur.next;
        return cur.data;
    }

    public void set(int index, T value) {
        checkIndex(index);
        Node cur = head;
        for (int i = 0; i < index; i++) cur = cur.next;
        cur.data = value;
    }

    public T removeAt(int index) {
        checkIndex(index);

        if (index == 0) return removeFirst();

        Node prev = head;
        for (int i = 0; i < index - 1; i++) prev = prev.next;

        Node target = prev.next;
        prev.next = target.next;

        if (target == tail) tail = prev;

        size--;
        return target.data;
    }

    public T findFirst(Matcher<T> matcher) {
        Node cur = head;
        while (cur != null) {
            if (matcher.matches(cur.data)) return cur.data;
            cur = cur.next;
        }
        return null;
    }

    // ======== NUEVO: índice en O(n) ========
    public int indexOf(Matcher<T> matcher) {
        Node cur = head;
        int idx = 0;
        while (cur != null) {
            if (matcher.matches(cur.data)) return idx;
            cur = cur.next;
            idx++;
        }
        return -1;
    }

    // ======== NUEVO: remover primero que cumpla (para UNDO borrar Loan por id) ========
    public T removeFirstMatch(Matcher<T> matcher) {
        if (head == null) return null;

        if (matcher.matches(head.data)) {
            return removeFirst();
        }

        Node prev = head;
        Node cur = head.next;

        while (cur != null) {
            if (matcher.matches(cur.data)) {
                prev.next = cur.next;
                if (cur == tail) tail = prev;
                size--;
                return cur.data;
            }
            prev = cur;
            cur = cur.next;
        }

        return null;
    }

    // Para que Services puedan listar sin colecciones
    public Object[] toArray() {
        Object[] out = new Object[this.size];
        Node cur = head;
        int i = 0;
        while (cur != null) {
            out[i++] = cur.data;
            cur = cur.next;
        }
        return out;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
    }

    @Override
    public String toString() {
        if (this.head == null) return "[]";

        StringBuilder sb = new StringBuilder("[");
        Node cur = this.head;
        while (cur != null) {
            sb.append(cur.data);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
