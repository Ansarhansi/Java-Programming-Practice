package com.ansarhansi.dsa.arrays.set1;

import java.util.HashSet;

public class Pair_up_target {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,8};
        int t=8;

        /// aporach 1

//        for (int i=0;i<a.length;i++){
//            if(a[i]==t)
//                System.out.println(a[i]);
//            for (int j=i+1;j<a.length;j++){
//                if(a[i]+a[j]==t)
//                    System.out.println(a[i]+"+"+a[j]+"="+t);
//            }
//        }

        /// apporach 2
HashSet<Integer>h=new HashSet<>();
for (int n:a){
    if(n==t)
        System.out.println(n);
    int comp=t-n;
    if(h.contains(comp)){
        System.out.println(comp+"+"+n+"="+t);

    }
    h.add(n);
}
    }
}
