package com.ansarhansi.dsa.arrays.set1;

import java.util.HashMap;
import java.util.Map;

public class Frequency_Element {
    public static void main(String[] args) {
        int a[]={1,2,3,1,4,2,5,3,1,4};

        /// apporach 1 brute force

//        for (int i=0;i<a.length;i++){
//            boolean found =false;
//            int count=0;
//            for (int k=0;k<i;k++){
//                if(a[i]==a[k])
//                {
//                    found=true;
//                    break;
//                }
//
//            }
//            if(found)
//                continue;
//            for (int j=0;j<a.length;j++){
//                if(a[i]==a[j]){
//           count++;
//
//                }
//            }
//            System.out.println(a[i]+"occurs ->"+ " "+ count +"times");
//        }

        /// apporach 2 using Hahsmap

        HashMap<Integer,Integer>h= new HashMap<>();
        for(int n:a)
            h.put(n,h.getOrDefault(n,0)+1);

        for (Map.Entry<Integer,Integer>e:h.entrySet()){
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
