public class DoublyLinkedList {

    private static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // Insert at beginning: O(1)
    public void insertFirst(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    // Insert at end: O(1)
    public void insertLast(int value) {
        Node newNode = new Node(value);

        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    // Forward traversal: O(n)
    public void displayForward() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    // Backward traversal: O(n)
    public void displayBackward() {
        Node current = tail;

        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) {
                System.out.print(" <-> ");
            }
            current = current.prev;
        }
        System.out.println();
    }

    // Delete first node: O(1)
    public Integer deleteFirst() {
        if (head == null) {
            return null;
        }

        int val = head.data;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return val;
    }

    // Delete last node: O(1)
    public Integer deleteLast() {
        if (tail == null) {
            return null;
        }

        int val = tail.data;

        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return val;
    }

    // Delete a node by value: O(n)
    public boolean deleteByValue(int value) {
        Node current = head;

        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        unlink(current);
        return true;
    }

    // Delete the node before a given value: O(n)
    public boolean deleteBeforeValue(int value) {
        Node current = head;

        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null || current.prev == null) {
            return false;
        }

        unlink(current.prev);
        return true;
    }

    // Delete the node after a given value: O(n)
    public boolean deleteAfterValue(int value) {
        Node current = head;

        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null || current.next == null) {
            return false;
        }

        unlink(current.next);
        return true;
    }

    // Find min value in DLL: O(n)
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

    // Find max value in DLL: O(n)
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

    // Helper to unlink a node safely
    private void unlink(Node node) {
        if (node == null) {
            return;
        }

        if (node == head && node == tail) {
            head = tail = null;
        } else if (node == head) {
            head = head.next;
            head.prev = null;
        } else if (node == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        size--;
    }
}
