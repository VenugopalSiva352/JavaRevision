package org.learning;

import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        int[] integers= new int[20];


        String[] strings= {"ravi","raju","syam","sundar","kavi","gopi","siva","ramu","Ramya","Jaanu","Pavani"};


        integers =Arrays.stream(strings).mapToInt(String::length).toArray();
        System.out.println(integers);

        System.out.println(Arrays.toString(integers));
        Arrays.stream(strings).filter(s -> s.length()<=4)
        .map(s -> s.toUpperCase())
                .forEach(s -> System.out.println(s));
    }
}
