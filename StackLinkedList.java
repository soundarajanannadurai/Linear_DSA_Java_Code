package com.Stackappln;
import java.util.*;

class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data=data;
		next=null;
	}
}

class linkedStack{
	Node top;
	
	public boolean isEmpty() {
		if(top==null) {
			return true;
		}
		return false;
	}
	
	public void push(int data) {
		Node newNode=new Node(data);
		if(isEmpty()) {
			top=newNode;
		}
		else {
			newNode.next=top;
			top=newNode;
		}
	}
	
	public void pop() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			int value=top.data;
			top=top.next;
			System.out.println(value);
		}
	}
	
	public void peek() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			int value=top.data;
			System.out.println(value);
		}
	}
	
	public void display() {
		if(isEmpty()) {
			System.out.println("Stack is empty");
		}
		else {
			Node current=top;
			while(current!=null) {
				System.out.print(current.data+"->");
				current=current.next;
			}
			System.out.println("Null");
		}
	}
	
	public int size() {
		if(isEmpty()) {
			return 0;
		}
		int s=0;
		Node current=top;
		while(current!=null) {
			s++;
			current=current.next;
		}
		return s;
	}
}
public class StackLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		linkedStack st=new linkedStack();
		st.push(10);
		st.push(20);
		st.push(30);
		st.display();
		st.pop();
		st.peek();
		System.out.println(st.size());
		st.pop();
		st.pop();
		st.pop();
	}

}
