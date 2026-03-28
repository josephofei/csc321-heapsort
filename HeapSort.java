 import java.util.List;

public class HeapSort {

    /**
     * Sorts a list of strings using HeapSort.
     * @param arr the list of strings to sort
     * @param order 0 for ascending, otherwise descending
     */
    public static void heapSort(List<String> arr, int order) {
        int n = arr.size();

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, order);
        }

        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapify(arr, i, 0, order);
        }
    }

    /**
     * Maintains heap property for subtree rooted at index i.
     */
    private static void heapify(List<String> arr, int n, int i, int order) {
        int extreme = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (order == 0) {
            if (left < n && arr.get(left).compareTo(arr.get(extreme)) > 0) {
                extreme = left;
            }
            if (right < n && arr.get(right).compareTo(arr.get(extreme)) > 0) {
                extreme = right;
            }
        } else {
            if (left < n && arr.get(left).compareTo(arr.get(extreme)) < 0) {
                extreme = left;
            }
            if (right < n && arr.get(right).compareTo(arr.get(extreme)) < 0) {
                extreme = right;
            }
        }

        if (extreme != i) {
            swap(arr, i, extreme);
            heapify(arr, n, extreme, order);
        }
    }

    /**
     * Swaps two elements in the list.
     */
    private static void swap(List<String> arr, int i, int j) {
        String temp = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, temp);
    }
}
