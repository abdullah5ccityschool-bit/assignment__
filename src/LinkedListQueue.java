public class LinkedListQueue {

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // Enqueue: O(1)
    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Dequeue: O(1)
    public Integer dequeue() {
        if (head == null) {
            return null;
        }

        int val = head.data;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        size--;
        return val;
    }

    // Peek: O(1)
    public Integer peek() {
        return (head == null) ? null : head.data;
    }

    // Display: O(n)
    public void display() {
        if (head == null) {
            System.out.println("(empty)");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    // Min: O(n)
    public Integer findMin() {
        if (head == null) {
            return null;
        }

        int min = head.data;
        Node current = head.next;

        while (current != null) {
            if (current.data < min) {
                min = current.data;
            }
            current = current.next;
        }
        return min;
    }

    // Max: O(n)
    public Integer findMax() {
        if (head == null) {
            return null;
        }

        int max = head.data;
        Node current = head.next;

        while (current != null) {
            if (current.data > max) {
                max = current.data;
            }
            current = current.next;
        }
        return max;
    }

    public int size() {
        return size;
    }
}
