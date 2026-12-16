package com.ansarhansi.dsa.arrays.set1;

import javax.print.attribute.HashPrintJobAttributeSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Find_Duplicate_Elements {
    public static void main(String[] args) {
        /// apporach 1 brute force
        int a[] = {1, 2, 3, 1, 4, 2, 5,2,4, 6,1};

        for (int i=0;i<a.length;i++){
            boolean isfound=false;
            for (int k=0;k<i;k++){
                if(a[i]==a[k])
                {
                    isfound=true;
                    break;
                }
            }
            if(isfound)
                continue;
            for (int j=i+1;j<a.length;j++){
                if(a[i]==a[j])
                {
                    System.out.print(a[i]+" ");
                    break;
                }
            }
        }

        /// apporach 2 using Hashset

//       HashSet<Integer>see= new HashSet<>();
//       HashSet<Integer>dup=new HashSet<>();
//       for(int n:a ){
//           if(!see.add(n))
//               dup.add(n);
//       }
//        System.out.println(dup);

        /// apporach 3
//        HashMap<Integer,Integer>h= new HashMap<>();
//        for(int n:a){
//            h.put(n,h.getOrDefault(n,0)+1);
//
//        }
//        for (Map.Entry<Integer,Integer>e:h.entrySet()){
//           if(e.getValue()>1)
//               System.out.print(e.getKey() + " ");
//        }
    }
}
