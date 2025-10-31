package com.HandsOn;

import java.util.Scanner;

public class InsertionSort {
	
	 public static int[] insertionSort(int[] arr) {
	        int n=arr.length;
	        for(int i=0;i<n;i++){
	            int j=i;
	            while(j>0 && arr[j-1]>arr[j]){
	                int temp=arr[j-1];
	                arr[j-1]=arr[j];
	                arr[j]=temp;
	                j--;
	            }
	        }
	        return arr;
	    }
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		insertionSort(arr);
		for(int i:arr) {
			System.out.print(i+" ");
		}
	}
}
