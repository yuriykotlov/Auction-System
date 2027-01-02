package org.example.structures;

public class HashTable<T> {

    private static class Entry<T> {
        int key;
        T value;

        Entry(int key, T value) {
            this.key = key;
            this.value = value;
        }
    }

    private CustomLinkedList<Entry<T>>[] buckets;

    @SuppressWarnings("unchecked")
    public HashTable(int size) {
        buckets = (CustomLinkedList<Entry<T>>[]) new CustomLinkedList<?>[size];

        for (int i = 0; i < size; i++) {
            buckets[i] = new CustomLinkedList<>();
        }
    }

    private int hash(int key) {
        return key % buckets.length;
    }

    public void put(int key, T value) {
        int index = hash(key);
        ListNode<Entry<T>> node = buckets[index].getHead();

        while (node != null) {
            if (node.getData().key == key) {
                node.getData().value = value;
                return;
            }
            node = node.getNext();
        }

        buckets[index].add(new Entry<>(key, value));
    }

    public T get(int key) {
        ListNode<Entry<T>> node = buckets[hash(key)].getHead();

        while (node != null) {
            if (node.getData().key == key) {
                return node.getData().value;
            }
            node = node.getNext();
        }
        return null;
    }

    public boolean remove(int key) {
        ListNode<Entry<T>> node = buckets[hash(key)].getHead();

        while (node != null) {
            if (node.getData().key == key) {
                return buckets[hash(key)].remove(node.getData());
            }
            node = node.getNext();
        }
        return false;
    }
}