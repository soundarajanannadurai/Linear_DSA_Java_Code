package com.HandsOn;

import java.util.Scanner;

public class MergeSort {

	public static void split(int[] arr,int left,int right){
        if(left<right){
            int mid=(left+right)/2;
            split(arr,left,mid);
            split(arr,mid+1,right);

            merge(arr,left,mid,right);
        }
	}
	public static void merge(int[] arr,int left,int mid,int right){
        int n1=mid-left+1;
        int n2=right-mid;
        int[] l=new int[n1];
        int[] r=new int[n2];

        for(int i=0;i<n1;i++){
            l[i]=arr[left+i];
        }
        for(int j=0;j<n2;j++){
            r[j]=arr[mid+1+j];
        }

        int i=0,j=0,k=left;

        while(i<n1 && j<n2){
            if(l[i]<=r[j]){
                arr[k++]=l[i++];
            }
            else{
                arr[k++]=r[j++];
            }
        }

        while(i<n1){
            arr[k++]=l[i++];
        }
        while(j<n2){
            arr[k++]=r[j++];
        }
    }
   
    public static void main(String[] args) {
    	Scanner scan= new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=scan.nextInt();
		}

        split(arr, 0, arr.length - 1);
        
        for(int s:arr) {
			System.out.print(s+" ");
		}
    }
}
