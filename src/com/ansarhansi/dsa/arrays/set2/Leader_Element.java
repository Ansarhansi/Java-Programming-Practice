package com.ansarhansi.dsa.arrays.set2;

public class Leader_Element {
    public static void main(String[] args) {
        int a[]={16,17,4,3,5,2};

        ///apporach 1 using nested loop

        for (int i=0;i<a.length;i++){
            boolean lead=true;
            for(int j=i+1;j<a.length;j++){
                if(a[i]<a[j])
                {
                    lead=false;
                    break;
                }

            }
            if (lead)
                System.out.print(a[i]+ " ");
        }

        /// apporach 2 optimise
//        int max=a[a.length-1];
//        System.out.print(max+" ");
//        for (int i=a.length-2;i>=0;i--){
//            if (a[i]>max)
//            {
//                max=a[i];
//                System.out.print(max+" ");
//            }
//        }
    }
}
