package Week4;

import java.util.*;

/**
 * Problem 5: Account ID Lookup in Transaction Logs
 */

public class AccountIdSearch {

    static int comparisons = 0;

    // 🔥 LINEAR SEARCH (first occurrence)
    public static int linearSearchFirst(String[] arr, String target) {
        comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    // 🔥 LINEAR SEARCH (last occurrence)
    public static int linearSearchLast(String[] arr, String target) {
        comparisons = 0;

        for (int i = arr.length - 1; i >= 0; i--) {
            comparisons++;
            if (arr[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    // 🔥 BINARY SEARCH (find any occurrence)
    public static int binarySearch(String[] arr, String target) {
        comparisons = 0;

        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) return mid;
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }

        return -1;
    }

    // 🔥 COUNT OCCURRENCES (using binary search expansion)
    public static int countOccurrences(String[] arr, String target) {
        int index = binarySearch(arr, target);
        if (index == -1) return 0;

        int count = 1;

        // left side
        int i = index - 1;
        while (i >= 0 && arr[i].equals(target)) {
            count++;
            i--;
        }

        // right side
        i = index + 1;
        while (i < arr.length && arr[i].equals(target)) {
            count++;
            i++;
        }

        return count;
    }

    public static void main(String[] args) {

        String[] logs = {"accA", "accB", "accB", "accC"};

        // 🔹 Linear Search
        int first = linearSearchFirst(logs, "accB");
        System.out.println("Linear First accB: index " + first +
                " (" + comparisons + " comparisons)");

        int last = linearSearchLast(logs, "accB");
        System.out.println("Linear Last accB: index " + last +
                " (" + comparisons + " comparisons)");

        // 🔹 Binary Search (requires sorted array)
        Arrays.sort(logs);

        int index = binarySearch(logs, "accB");
        System.out.println("\nBinary accB: index " + index +
                " (" + comparisons + " comparisons)");

        int count = countOccurrences(logs, "accB");
        System.out.println("Count of accB: " + count);
    }
}