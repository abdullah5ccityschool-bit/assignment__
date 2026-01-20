public class Main {

    public static void main(String[] args) {
        System.out.println(" Doubly Linked List ");
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertFirst(10);
        dll.insertFirst(20);
        dll.insertLast(30);
        dll.insertLast(40);
        dll.insertLast(5);
        dll.insertLast(50);
        System.out.print("Forward: ");
        dll.displayForward();
        System.out.print("Backward: ");
        dll.displayBackward();
        System.out.println("deleteFirst(): " + dll.deleteFirst());
        System.out.println("deleteLast(): " + dll.deleteLast());
        System.out.print("dll Forward after deleteFirst & deleteLast: ");
        dll.displayForward();
        dll.insertFirst(20);
        System.out.print("Forward after reinsertFirst(20): ");
        dll.displayForward();
        System.out.println("deleteByValue(20): " + dll.deleteByValue(20));
        System.out.print("Forward after deleteByValue(20): ");
        dll.displayForward();
        System.out.println("deleteBeforeValue(30): " + dll.deleteBeforeValue(30));
        System.out.print("Forward after deleteBeforeValue(30): ");
        dll.displayForward();
        dll.insertFirst(20);
        System.out.print("Forward after reinsertFirst(20): ");
        dll.displayForward();
        System.out.println("deleteAfterValue(20): " + dll.deleteAfterValue(20));
        System.out.print("Forward after deleteAfterValue(20): ");
        dll.displayForward();
        Integer minDll = dll.findMin();
        Integer maxDll = dll.findMax();
        System.out.println("DLL Min: " + minDll);
        System.out.println("DLL Max: " + maxDll);
        System.out.println("\nTime Complexity (DLL):");
        System.out.println("- insertFirst: O(1), insertLast: O(1)");
        System.out.println("- deleteFirst: O(1), deleteLast: O(1)");
        System.out.println("- deleteByValue / deleteBeforeValue / deleteAfterValue: O(n)");
        System.out.println("- findMin / findMax: O(n)\n");


        //Array queue
        ArrayQueue arrayQueue = new ArrayQueue(3);
        arrayQueue.enqueue(10);
        arrayQueue.enqueue(20);
        arrayQueue.enqueue(30);
        System.out.print("Queue after 3 enqueues: ");
        arrayQueue.display();
        arrayQueue.enqueue(40); // triggers resize
        System.out.print("Queue after enqueue(40): ");
        arrayQueue.display();
        System.out.println("peek(): " + arrayQueue.peek());
        System.out.println("dequeue(): " + arrayQueue.dequeue());
        System.out.print("Queue after dequeue(): ");
        arrayQueue.display();
        System.out.println("ArrayQueue Min: " + arrayQueue.findMin());
        System.out.println("ArrayQueue Max: " + arrayQueue.findMax());

        // Linked List Queue
        LinkedListQueue listQueue = new LinkedListQueue();
        listQueue.enqueue(2);
        listQueue.enqueue(4);
        listQueue.enqueue(6);
        listQueue.enqueue(8);
        System.out.print("LinkedListQueue: ");
        listQueue.display();
        System.out.println("peek(): " + listQueue.peek());
        System.out.println("dequeue(): " + listQueue.dequeue());
        System.out.print("After dequeue(): ");
        listQueue.display();
        System.out.println("LinkedListQueue Min: " + listQueue.findMin());
        System.out.println("LinkedListQueue Max: " + listQueue.findMax());
        System.out.println("\nComparison (Array Queue vs Linked List Queue):");
        System.out.println("- Enqueue: O(1) amortized vs O(1)");
        System.out.println("- Dequeue: O(1) vs O(1)");
        System.out.println("- Peek: O(1) vs O(1)");
        System.out.println("- Min/Max: O(n) for both");
        System.out.println("- Memory: array uses contiguous memory, linked list uses extra pointers\n");


        //Searching
        int[] sorted = {3, 8, 12, 20, 25, 30};
        System.out.println("Binary Search Iterative (20): index = " + Searching.binarySearchIterative(sorted, 20));
        System.out.println("Binary Search Recursive (25): index = "
                + Searching.binarySearchRecursive(sorted, 25, 0, sorted.length - 1));
        System.out.println("Recursive Linear Search (12): index = "
                + Searching.linearSearchRecursive(sorted, 12, 0));
        System.out.println("Min recursion: " + Searching.findMinRecursive(sorted, 0));
        System.out.println("Max recursion: " + Searching.findMaxRecursive(sorted, 0));

        //recursion
        System.out.println("factorial(5) = " + Recursion.factorial(5));
        System.out.println("fibonacci(6) = " + Recursion.fibonacci(6));
        int[] arrSum = {2, 4, 6, 8};
        System.out.println("sumArray = " + Recursion.sumArray(arrSum, 0));
        int[] arrSorted = {3, 5, 7, 9};
        System.out.println("isSorted = " + Recursion.isSorted(arrSorted, 0));

        //Sorting
        int[] data = {5, 1, 4, 2, 8};
        int[] mergeArr = Sorting.copyArray(data);
        Sorting.mergeSort(mergeArr);
        System.out.print("Merge Sort: ");
        Sorting.printArray(mergeArr);
        int[] quickArr = Sorting.copyArray(data);
        Sorting.quickSort(quickArr, 0, quickArr.length - 1);
        System.out.print("Quick Sort: ");
        Sorting.printArray(quickArr);

        //binary tree search
        binarySearchTree bst = new binarySearchTree();
        int[] bstValues = {50, 30, 70, 20, 40, 60, 80};
        for (int v : bstValues) {
            bst.insert(v);
        }
        System.out.print("Inorder: ");
        bst.inorder();
        System.out.print("Preorder: ");
        bst.preorder();
        System.out.print("Postorder: ");
        bst.postorder();
        System.out.println("Search 60: " + bst.search(60));
        System.out.println("Delete 80: " + bst.delete(80));
        System.out.print("Inorder after delete: ");
        bst.inorder();
        System.out.println("BST Min: " + bst.findMin());
        System.out.println("BST Max: " + bst.findMax());
        System.out.println("Total nodes: " + bst.countNodes());
        System.out.println("Leaf nodes: " + bst.countLeafNodes());
        System.out.println("Tree height: " + bst.height());
    }
}
