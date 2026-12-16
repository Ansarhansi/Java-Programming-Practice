package com.ansarhansi.dsa.arrays.set1;

public class Missing_Range {
    public static void main(String[] args) {
        int a[]={1,2,3,7,15};
        int e=a[0];
        for (int i=0;i<a.length;i++){
            while (e<a[i]){
                System.out.print(e+" ");
                e++;
            }
            e=a[i]+1;
        }
    }
}
