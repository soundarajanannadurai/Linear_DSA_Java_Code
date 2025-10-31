package com.HandsOn;

import java.util.Scanner;

public class QuickSort {
	
	public static void quick(int[] arr,int start,int end){
        if(start<end){
            int p=partition(arr,start,end);
            quick(arr,start,p-1);
            quick(arr,p+1,end);
        }
	}
	
	public static int partition(int[] arr,int start,int end) {
		int pivot=start;
		int left=start+1;
		int right=end;
		
		while(left<=right) {
			while(left<=end && arr[left]<=arr[pivot]) {
				left++;
			}
			while(right>=start && arr[right]>arr[pivot]) {
				right--;
			}
			if(left<right) {
				int temp=arr[left];
				arr[left]=arr[right];
				arr[right]=temp;
			}
		}
		int temp=arr[pivot];
		arr[pivot]=arr[right];
		arr[right]=temp;
		return right;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		quick(arr,0,n-1);
		for(int i:arr) {
			System.out.print(i+" ");
		}
	}

}
