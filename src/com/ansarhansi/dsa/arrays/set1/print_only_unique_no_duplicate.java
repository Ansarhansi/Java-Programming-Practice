package com.ansarhansi.dsa.arrays.set1;

import java.util.HashMap;
import java.util.Map;

public class print_only_unique_no_duplicate {
    public static void main(String[] args) {
        int a[] = {1, 2, 3, 1, 4, 2, 5, 6};
//        for (int i=0;i<a.length;i++){
//            boolean found =false;
//            for (int j=0;j<a.length;j++){
//                if(i!=j &&a[i]==a[j])
//                {
//                    found=true;
//                    break;
//                }
//            }
//
//            if (!found)
//                System.out.print(a[i]+" ");
//        }

              HashMap<Integer,Integer>h= new HashMap<>();
        for(int n:a){
            h.put(n,h.getOrDefault(n,0)+1);

        }
        for (Map.Entry<Integer,Integer>e:h.entrySet()){
           if(e.getValue()==1)
               System.out.print(e.getKey() + " ");
        }
    }


}
