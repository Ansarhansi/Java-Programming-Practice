package com.ansarhansi.dsa.arrays.set1;

public class SecondMaximum {
	public static void main(String[] args) {
		int a[]= {1,2,3,4,8,6,9,5};
		int f_m=0,s_m=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>f_m)
			{
				s_m=f_m;
				f_m=a[i];
			}
			else if(a[i]>s_m && a[i]!=f_m)
				s_m=a[i];
		}
		System.out.println(f_m);
		System.out.println(s_m);
		
	}

}
