package com.ansarhansi.dsa.arrays.set2;

import java.util.HashSet;

public class union {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,2};
        int b[]={2,3,5,6,7,3};

        HashSet<Integer> h=new HashSet<>();

        for (int n:a)
            h.add(n);
        for (int n:b)
            h.add(n);
        System.out.println(h);
    }
}
