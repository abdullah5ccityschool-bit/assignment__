public class Searching {

    // complexity: Time O(log n), Space O(1)
    public static int binarySearchIterative(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // complexity: Time O(log n), Space O(log n)
    public static int binarySearchRecursive(int[] arr, int target, int low, int high) {
        if (low > high) return -1;

        int mid = low + (high- low) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) return binarySearchRecursive(arr, target, mid + 1, high);
        return binarySearchRecursive(arr, target, low, mid - 1);
    }

    // complexity: Time O(n), Space O(n)
    public static int linearSearchRecursive(int[] arr, int target, int index) {
        if (index >= arr.length) return -1;
        if (arr[index] == target) return index;
        return linearSearchRecursive(arr, target, index + 1);
    }

    // complexity: Time O(n), Space O(n)
    public static int findMinRecursive(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index];
        int minRest = findMinRecursive(arr, index + 1);
        return (arr[index] < minRest) ? arr[index] : minRest;
    }

    // complexity: Time O(n), Space O(n)
    public static int findMaxRecursive(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index];
        int maxRest = findMaxRecursive(arr, index + 1);
        return (arr[index] > maxRest) ? arr[index] : maxRest;
    }
}