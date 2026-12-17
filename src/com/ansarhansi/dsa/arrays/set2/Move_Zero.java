package com.ansarhansi.dsa.arrays.set2;

import java.util.Arrays;

public class Move_Zero {
    public static void main(String[] args) {
        int a[]={1,0,2,0,0,4,0,3};
        int j=0;
        for (int i=0;i< a.length;i++){
            if(a[i]!=0){
                int t=a[i];
                a[i]=a[j];
                a[j]=t;
                j++;
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
