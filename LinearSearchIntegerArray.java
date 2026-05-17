public class LinearSearchIntegerArray {

    // Linear search method
    public static int linearSearch(int[] arr, int key) {

        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {

            comparisons++;

            if (arr[i] == key) {
                System.out.println("Comparisons made: " + comparisons);
                return i;
            }
        }

        System.out.println("Comparisons made: " + comparisons);
        return -1;
    }

    public static void main(String[] args) {

        // Array with at least 10 values
        int[] arr = {5, 12, 18, 7, 3, 25, 30, 9, 14, 40};

        // 1. Value at beginning
        System.out.println("Search 5 (beginning): Index = " + linearSearch(arr, 5));

        System.out.println("----------------------");

        // 2. Value at end
        System.out.println("Search 40 (end): Index = " + linearSearch(arr, 40));

        System.out.println("----------------------");

        // 3. Value not in array
        System.out.println("Search 100 (not found): Index = " + linearSearch(arr, 100));
    }
}