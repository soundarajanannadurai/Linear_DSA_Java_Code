package com.Stackappln;
import java.util.*;

class stacks{
	int capacity;
	int top;
	int[] arr;
	
	stacks(int capacity){
		this.capacity=capacity;
		top=-1;
		arr=new int[capacity];
	}
	
	public boolean isEmpty() {
		if(top==-1) {
			return true;
		}
		return false;
	}
	
	public boolean isFull() {
		if(top==capacity-1) {
			return true;
		}
		return false;
	}
	
	public void push(int data) {
		if(isFull()) {
			System.out.println("Stack is full");
		}
		else {
			top++;
			arr[top]=data;
		}
	}
	
	public void pop() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			int value=arr[top];
			top--;
			System.out.println("Element poped out is : "+value);
		}
	}
	
	public void peek() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			int value=arr[top];
			System.out.println("Element poped out is : "+value);
		}
	}
	
	public int size() {
		if(isEmpty()) {
			return 0;
		}
		int s=0;
		for(int i=top;i>=0;i--) {
			s++;
		}
		return s;
	}
	
	public void display() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		for(int i=top;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	public void minimum() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		Arrays.sort(arr);
		System.out.println(arr[0]);
	}
}
public class Stack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		stacks st=new stacks(3);
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		st.pop();
		st.pop();
		st.push(90);
		st.display();
		System.out.println(st.size());
		st.minimum();
	}

}
