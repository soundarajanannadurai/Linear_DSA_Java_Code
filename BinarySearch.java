package com.HandaOnappln;

import java.util.Scanner;

public class BinarySearch {
	
	public static  int search(int[] arr, int target) {
	       int n=arr.length;
	        int left=0;
	        int right=n-1;
	        while(left<=right){
	            int mid=(left+right)/2;
	            if(arr[mid]>target){
	                right=mid-1;
	            }
	            else if(arr[mid]<target){
	                left=mid+1;
	            }
	            else if(arr[mid]==target){
	                return mid;
	            }
	            else{
	                return -1;
	            }
	        }
	        return -1;
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		int target=scan.nextInt();
		int a=search(arr,target);
		System.out.println(a+1);
	}

}
