package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class RemovingDuplicateDemo
{
    public static void main(String[] args)
    {
        Integer[] arr = {1,2,3,4,5,6,7,8};

        Set<Integer> set1 = new HashSet<>(Arrays.asList(arr));
        System.out.println(set1);

        Set<Integer> set2 = new LinkedHashSet<>(Arrays.asList(arr));
        System.out.println(set2);

        List<Integer> unique = Arrays.stream(arr)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(unique);


    }
}
