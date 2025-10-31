package com.HandaOnappln;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		int target=scan.nextInt();
		for(int i=0;i<n;i++) {
			if(arr[i]==target) {
				System.out.println(i+1);
				return;
			}
		}
		System.out.println("-1");
	}

}
