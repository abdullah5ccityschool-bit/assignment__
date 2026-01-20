public class ArrayQueue {

    private int[] data;
    private int head;
    private int tail;
    private int size;

    public ArrayQueue(int initialCapacity) {
        if (initialCapacity <= 0) {
            initialCapacity = 1;
        }
        data = new int[initialCapacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // Enqueue: O(1) ; resize is O(n) but happens rarely
    public void enqueue(int value) {
        if (size == data.length) {
            resize(data.length * 2);
        }

        data[tail] = value;
        tail = (tail + 1) % data.length;
        size++;
    }

    // Dequeue: O(1)
    public Integer dequeue() {
        if (size == 0) {
            return null;
        }

        int val = data[head];
        head = (head + 1) % data.length;
        size--;
        return val;
    }

    // Peek: O(1)
    public Integer peek() {
        if (size == 0) {
            return null;
        }
        return data[head];
    }

    // Display: O(n)
    public void display() {
        if (size == 0) {
            System.out.println("(empty)");
            return;
        }

        for (int i = 0; i < size; i++) {
            int index = (head + i) % data.length;
            System.out.print(data[index]);

            if (i != size - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println(" (capacity=" + data.length + ")");
    }

    // Min: O(n)
    public Integer findMin() {
        if (size == 0) {
            return null;
        }

        int min = data[head];
        for (int i = 1; i < size; i++) {
            int index = (head + i) % data.length;
            if (data[index] < min) {
                min = data[index];
            }
        }
        return min;
    }

    // Max: O(n)
    public Integer findMax() {
        if (size == 0) {
            return null;
        }

        int max = data[head];
        for (int i = 1; i < size; i++) {
            int index = (head + i) % data.length;
            if (data[index] > max) {
                max = data[index];
            }
        }
        return max;
    }

    private void resize(int newCapacity) {
        System.out.println(
                "Resizing array queue: " + data.length + " -> " + newCapacity
        );

        int[] newData = new int[newCapacity];

        for (int i = 0; i < size; i++) {
            int oldIndex = (head + i) % data.length;
            newData[i] = data[oldIndex];
        }

        data = newData;
        head = 0;
        tail = size;
    }
}
