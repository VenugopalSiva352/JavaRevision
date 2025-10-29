package org.learning.streams;

import java.util.ArrayList;
import java.util.List;

public class C {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(100);
        list.add(200);
        list.add(100);
        list.add(200);
        list.remove(0);

        System.out.println(list);
    }
}
