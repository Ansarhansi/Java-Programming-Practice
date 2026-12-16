package com.ansarhansi.dsa.arrays.set1;

public class Missing_Element {
    public static void main(String[] args) {
        int a[] = {1, 2,3,5};
        int n = a.length+1;

        /// apporach 2 using sum of natural formula
//        int sum = 0;
        int miss = 0;
//        int t_sum = (n * (n + 1)) / 2;
//        for (int i = 0; i < a.length; i++) {
//            sum += a[i];
//        }
//        miss=t_sum-sum;
//        System.out.println(miss);

        /// using  Xor logic
//
//        int xor1=0;
//        int xor2=0;
//        for(int i=0;i<=n;i++){
//            xor1=xor1^i;
//        }
//        for (int i=0;i<a.length;i++){
//            xor2=xor2^a[i];
//        }
//        miss=xor1^xor2;
//        System.out.println(miss);
    }
}
