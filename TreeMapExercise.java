 package com.map;

import java.util.*;

public class TreeMapExercise {
    public static void main(String[] args) {

        Map<String, Integer> mp =
            new TreeMap<>(
                Comparator.comparingInt(String::length)
                          .thenComparing(Comparator.naturalOrder())
            );

        mp.put("Prerna", 1);
        mp.put("Sinha", 2);
        mp.put("Mini", 25);
        mp.put("Arpana", 23);

        System.out.println(mp);
    }
}
