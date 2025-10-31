package com.Queueappln;
import java.util.*;

class queue{
	int capacity;
	int[] arr;
	int front;
	int rear;
	
	queue(int capacity){
		this.capacity=capacity;
		front=-1;
		rear=-1;
		arr=new int[capacity];
	}
	
	public boolean isFull() {
		if(rear==capacity-1) {
			return true;
		}
		return false;
	}
	
	public boolean isEmpty() {
		if(front==-1 || front>rear) {
			return true;
		}
		return false;
	}
	
	public void enqueue(int data) {
		if(isFull()) {
			System.out.println("Queue is full");
		}
		else {
			if(isEmpty()){
				front=0;
			}
			arr[++rear]=data;
		}
	}
	
	public void dequeue() {
		if(isEmpty()) {
			System.out.println("Queue is Empty");
		}
		else {
			int value=arr[front];
			if(front==rear) {
				front=-1;
				rear=-1;
			}
			else {
				front++;
			}
			System.out.println("Deleted value : "+value);
		}
	}
	
	public void front() {
		if(isEmpty()) {
			System.out.println("Queue is Empty");
		}
		else {
			int value=arr[front];
			System.out.println("first value : "+value);
		}
	}
	
	public void display() {
		if(isEmpty()) {
			System.out.println("Queue is Empty");
		}
		else {
			for(int i=front;i<=rear;i++) {
				System.out.println(arr[i]);
			}
		}
	}
}
public class Queue_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		queue q=new queue(3);
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.enqueue(40);
		q.dequeue();
		q.dequeue();
		q.dequeue();
		q.enqueue(40);
		q.display();
	}

}
