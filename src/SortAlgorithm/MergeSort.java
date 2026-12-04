package SortAlgorithm;

import java.util.ArrayList;
import java.util.List;

public class MergeSort {
    /**
     * sort list of integer using merge sort algorithm.
     * @param list get a list of Integers.
     * @return List of Integer.
     */
    public static List<Integer> sort(List<Integer> list) {

        if (list.size() <= 1) {
            return list;
        }

        int mid = list.size() / 2;

        ArrayList<Integer> left = new ArrayList<>(list.subList(0, mid));
        ArrayList<Integer> right = new ArrayList<>(list.subList(mid, list.size()));

        return mergeArray(
                sort(left),
                sort(right)
        );
    }

    /**
     * merge two sorted List.
     * @param first one of array.
     * @param second second array.
     * @return single sorted list of two array.
     */
    private static List<Integer> mergeArray(List<Integer> first, List<Integer> second) {

        List<Integer> output = new ArrayList<>();

        while (!first.isEmpty() && !second.isEmpty()) {

            if (first.getFirst() <= second.getFirst()) {
                output.add(first.removeFirst());
            } else {
                output.add(second.removeFirst());
            }
        }

        output.addAll(first);
        output.addAll(second);

        return output;
    }
}