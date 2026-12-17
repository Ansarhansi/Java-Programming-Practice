package com.ansarhansi.dsa.arrays.set2;

import java.util.Arrays;

public class kth_rotate {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
        int k=2;
        int n=a.length;
        k=k%n;

        reverse(a,0,k-1);
        reverse(a,k,n-1);
        reverse(a,0,a.length-1);
        System.out.println(Arrays.toString(a));
    }
    public  static void reverse(int a[],int s ,int e){
        while(s<e){
            int t=a[s];
            a[s]=a[e];
            a[e]=t;
            s++;
            e--;
        }

    }

}
