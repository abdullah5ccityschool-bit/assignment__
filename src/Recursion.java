public class Recursion{

    // Factorial
    // Base case: n <= 1
    // Recursive case: n * factorial(n - 1)
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Fibonacci (simple recursion)
    // Base case: n <= 1
    // Recursive case: fib(n - 1) + fib(n - 2)
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Sum of array using recursion
    // Base case: index == arr.length
    // Recursive case: arr[index] + sumArray(arr, index + 1)
    public static int sumArray(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + sumArray(arr, index + 1);
    }

    // Check if array is sorted (ascending) using recursion
    // Base case: index >= arr.length - 1
    // Recursive case:arr[index] <= arr[index + 1] && isSorted(arr, index + 1)
    public static boolean isSorted(int[] arr, int index) {
        if (arr.length <= 1) {
            return true;
        }
        if (index >= arr.length - 1) {
            return true;
        }
        if (arr[index] > arr[index + 1]) {
            return false;
        }
        return isSorted(arr, index + 1);
    }

    // Min element using recursion
    public static int minArray(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }

        int minRest = minArray(arr, index + 1);
        return (arr[index] < minRest) ? arr[index] : minRest;
    }

    // Max element using recursion
    public static int maxArray(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }

        int maxRest = maxArray(arr, index + 1);
        return (arr[index] > maxRest) ? arr[index] : maxRest;
    }
}
