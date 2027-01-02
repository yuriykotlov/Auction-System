package org.example.structures;

public class CustomLinkedList<T> {
    private ListNode<T> head;

    public void add(T data) {
        ListNode<T> node = new ListNode<>(data);
        node.setNext(head);
        head = node;
    }

    public boolean remove(T data) {
        ListNode<T> current = head;
        ListNode<T> previous = null;

        while (current != null) {
            if (current.getData() == data) {
                if (previous == null) {
                    head = current.getNext();
                } else {
                    previous.setNext(current.getNext());
                }
                return true;
            }
            previous = current;
            current = current.getNext();
        }
        return false;
    }

    public ListNode<T> getHead() {
        return head;
    }
}