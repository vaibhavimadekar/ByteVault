package com.bytevault.bytevault.datastructures;

public class DoublyLinkedList {

    private Node head;

    private Node tail;

    public Node getHead() {
        return head;
    }

    public Node getTail() {
        return tail;
    }

    /**
     * Adds node to the front (Most Recently Used).
     */
    public void addFirst(Node node) {

        node.setPrevious(null);
        node.setNext(head);

        if (head != null) {
            head.setPrevious(node);
        }

        head = node;

        if (tail == null) {
            tail = node;
        }

    }

    /**
     * Removes a node from the list.
     */
    public void remove(Node node) {

        if (node == null) {
            return;
        }

        if (node.getPrevious() != null) {
            node.getPrevious().setNext(node.getNext());
        } else {
            head = node.getNext();
        }

        if (node.getNext() != null) {
            node.getNext().setPrevious(node.getPrevious());
        } else {
            tail = node.getPrevious();
        }

        node.setNext(null);
        node.setPrevious(null);
    }

    /**
     * Moves a node to the front (Most Recently Used).
     */
    public void moveToFront(Node node) {

        remove(node);

        addFirst(node);

    }

    /**
     * Removes and returns the Least Recently Used node.
     */
    public Node removeLast() {

        if (tail == null) {
            return null;
        }

        Node node = tail;

        remove(node);

        return node;

    }

}
