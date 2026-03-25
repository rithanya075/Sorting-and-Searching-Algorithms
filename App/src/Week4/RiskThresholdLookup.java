package Week4;

import java.util.*;

/**
 * Problem 6: Risk Threshold Binary Lookup
 */

public class RiskThresholdLookup {

    static int comparisons = 0;

    // 🔥 LINEAR SEARCH (unsorted)
    public static boolean linearSearch(int[] arr, int target) {
        comparisons = 0;

        for (int value : arr) {
            comparisons++;
            if (value == target) return true;
        }
        return false;
    }

    // 🔥 BINARY SEARCH FLOOR (largest ≤ target)
    public static int findFloor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1;
        comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) return arr[mid];

            if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return floor;
    }

    // 🔥 BINARY SEARCH CEILING (smallest ≥ target)
    public static int findCeiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int ceiling = -1;
        comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) return arr[mid];

            if (arr[mid] > target) {
                ceiling = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ceiling;
    }

    // 🔥 INSERTION POINT (lower_bound)
    public static int findInsertionIndex(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid;
        }

        return low;
    }

    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};

        int target = 30;

        // 🔹 Linear Search
        boolean found = linearSearch(risks, target);
        System.out.println("Linear Search: " +
                (found ? "Found" : "Not Found") +
                " (" + comparisons + " comparisons)");

        // 🔹 Binary Floor
        int floor = findFloor(risks, target);
        System.out.println("Floor(" + target + "): " + floor +
                " (" + comparisons + " comparisons)");

        // 🔹 Binary Ceiling
        int ceiling = findCeiling(risks, target);
        System.out.println("Ceiling(" + target + "): " + ceiling +
                " (" + comparisons + " comparisons)");

        // 🔹 Insertion Index
        int index = findInsertionIndex(risks, target);
        System.out.println("Insertion Index: " + index);
    }
}