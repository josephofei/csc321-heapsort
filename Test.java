import java.util.*;

public class Test {
    public static void main(String[] args) {
        List<String> arr = new ArrayList<>(Arrays.asList("pear", "apple", "orange", "banana"));

        HeapSort.heapSort(arr, 0);
        System.out.println(arr);
    }
}
