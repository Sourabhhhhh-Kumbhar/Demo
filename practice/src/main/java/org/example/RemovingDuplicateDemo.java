package org.example;

import java.util.*;
import java.util.stream.*;

public class RemovingDuplicateDemo
{
    public static void main(String[] args)
    {
        Integer[] arr = {1, 2, 2, 3, 4, 4, 5};

        // 1. Using HashSet (order not guaranteed)
        Set<Integer> set1 = new HashSet<>(Arrays.asList(arr));
        System.out.println(set1);

        // 2. Using LinkedHashSet (keeps original order)
        Set<Integer> set2 = new LinkedHashSet<>(Arrays.asList(arr));
        System.out.println(set2);

        // 3. Using Streams (Java 8+)
        List<Integer> unique = Arrays.stream(arr)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(unique);

        // 4. Using a plain loop
        List<Integer> result = new ArrayList<>();
        for (int item : arr) {
            if (!result.contains(item)) {
                result.add(item);
            }
        }
        System.out.println(result);

        // 5. Sorted array, in place (returns new length)
        int[] sorted = {1, 2, 2, 3, 4, 4, 5};
        int j = 0;
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] != sorted[j]) {
                sorted[++j] = sorted[i];
            }
        }
        int[] trimmed = Arrays.copyOf(sorted, j + 1);
        System.out.println(Arrays.toString(trimmed)); // [1, 2, 3, 4, 5]
    }
}