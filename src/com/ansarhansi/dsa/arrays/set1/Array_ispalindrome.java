package com.ansarhansi.dsa.arrays.set1;

public class Array_ispalindrome {
    public static void main(String[] args) {
        int a[]={1,2,3,1};
        System.out.println(ispali(a));
    }
    public static  boolean ispali(int a[])
    {
        int i=0,j=a.length-1;
        while(i<j){
            if(a[i]!=a[j])
                return  false;
            i++;
            j--;
        }
        return  true;
    }
}
