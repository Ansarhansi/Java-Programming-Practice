package com.ansarhansi.dsa.arrays.set1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Remove_Duplicate {
    public static void main(String[] args) {
        int a[]={1,2,3,1,4,2,5,3,1,4};

        /// apporach 1 brute force

//        for (int i=0;i<a.length;i++){
//            boolean found =false;
//            for (int j=0;j<i;j++){
//                if(a[i]==a[j])
//                {
//                    found=true;
//                    break;
//                }
//            }
//
//            if (!found)
//                System.out.print(a[i]+" ");
//        }

        /// apoorach 2 using HashSet

//        HashSet<Integer> see= new HashSet<>();
//
//       for(int n:a ){
//          see.add(n);
//       }
//        System.out.println(see);

        /// apoorach 2 using HashMap

        HashMap<Integer,Integer> h= new HashMap<>();
        for(int n:a){
            h.put(n,h.getOrDefault(n,0)+1);

        }
        for(int key:h.keySet())
            System.out.print(key+" ");


    }
}
