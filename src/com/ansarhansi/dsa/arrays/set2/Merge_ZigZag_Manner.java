package com.ansarhansi.dsa.arrays.set2;

import java.util.Arrays;

public class Merge_ZigZag_Manner {
    public static void main(String[] args) {
        int a[]={1,2,3};
        int b[]={4,5,6};
        int res[]=new int[a.length+b.length];
        int i=0,j=0,k=0;
        while (i<a.length || j<b.length){
            if(i<a.length)
                res[k++]=a[i++];
            if(j<b.length)
                res[k++]=b[j++];
        }
        System.out.println(Arrays.toString(res));
    }
}
