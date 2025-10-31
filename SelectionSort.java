package com.HandsOn;

import java.util.Scanner;

public class SelectionSort {
	
	public static int[] selectionSort(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(nums[j]<nums[min]){
                    min=j;
                }
            }
            int temp=nums[min];
                nums[min]=nums[i];
                nums[i]=temp;
        }
        return nums;
    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}
		selectionSort(arr);
		for(int i:arr) {
			System.out.print(i+" ");
		}
	}

}
