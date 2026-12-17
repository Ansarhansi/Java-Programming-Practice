package com.ansarhansi.dsa.arrays.set2;

import java.util.HashSet;

public class InterSection_wo_duplicate {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,2};
        int b[]={2,3,5,6,7,3};
//        for (int i=0;i<a.length;i++){
//            boolean found=false;
//            boolean alreadyfound=false;
//            for(int j=0;j< b.length;j++){
//                if(a[i]==b[j]){
//                    found=true;
//                    break;
//                }
//            }
//            for (int k=0;k<i;k++){
//                if (a[i]==a[k]){
//                    alreadyfound=true;
//                    break;
//                }
//            }
//            if(found && !alreadyfound)
//                System.out.print(a[i]+ " ");
//        }

        /// apoorach 2 using set logic

        HashSet<Integer>h=new HashSet<>();
        HashSet<Integer>r=new HashSet<>();
        for(int n:a)
            h.add(n);
            for(int n:b){
                if(h.contains(n))
                    r.add(n);
            }
        System.out.println(r);
    }
}
