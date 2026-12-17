package com.ansarhansi.dsa.arrays.set2;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Merge_sorted_array {
    public static void main(String[] args) {
        int a[]={1,2,3};
        int b[]={4,5,6};
        int res[]= new int[a.length+b.length];

        for (int i=0;i<res.length;i++){
          if(i<a.length)
              res[i]=a[i];
          else
              res[i]=b[i-a.length];
        }
        System.out.println(Arrays.toString(res));
    }
}
