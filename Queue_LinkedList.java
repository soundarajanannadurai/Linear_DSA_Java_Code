package com.Queueappln;

class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class queuel{
	Node front;
	Node rear;
	
	queuel(){
		front=null;
		rear=null;
	}
	
	public boolean isEmpty() {
		if(front==null) {
			return true;
		}
		return false;
	}
	
	public void enqueue(int data) {
		Node newNode=new Node(data);
		if(isEmpty()) {
			front=rear=newNode;
		}
		else {
			rear.next=newNode;
			rear=newNode;
		}
	}
	
	public void dequeue() {
		if(isEmpty()) {
			System.out.println("Queue is empty");
		}
		else {
			int value=front.data;
			front=front.next;
			if(front==null) {
				rear=null;
			}
			System.out.println("Removed element : "+value);
		}
	}
	
	public void peek() {
		if(isEmpty()) {
			System.out.println("Queue is empty");
		}
		else {
			int value=front.data;
			System.out.println("First element : "+value);
		}
	}
	
	public void display() {
		if(isEmpty()) {
			System.out.println("Queue is empty");
		}
		else {
			Node current=front;
			while(current!=null) {
				System.out.print(current.data+" ");
				current=current.next;
			}
			System.out.println();
		}
	}
}

public class Queue_LinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		queuel q=new queuel();
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.enqueue(40);
		q.dequeue();
		q.dequeue();
		q.dequeue();
		q.enqueue(50);
		q.display();
	}
}


	


