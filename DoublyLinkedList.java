package com.HandsOn1applncom.doubleappln;

import java.util.*;

//Doubly linked list
class Node{
	int data;
	Node prev;
	Node next;
	
	Node(int data){
		this.data=data;
		prev=null;
		next=null;
	}
}

class Double{
	private Node head;
	
	public boolean isEmpty() {
		if(head==null) {
			return true;
		}
		return false;
	}
	
	public int size() {
		if(head==null) {
			return 0;
		}
		Node current=head;
		int s=0;
		while(current!=null) {
			s++;
			current=current.next;
		}
		return s;
	}
	public void addbegin(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			return;
		}
		head.prev=newNode;
		newNode.next=head;
		head=newNode;
	}
	
	public void addend(int data) {
		if(head==null) {
			addbegin(data);
		}
		else {
			Node newNode=new Node(data);
			Node current=head;
			while(current.next!=null) {
				current=current.next;
			}
			current.next=newNode;
			newNode.prev=current;
		}
	}
	
	public void addAtSpecific(int data,int pos) {
		if(pos==1) {
			addbegin(data);
		}
		else if(pos==size()){
			addend(data);
		}
		else if(pos<1 || pos >size()) {
			System.out.println("Invalid position");
		}
		else {
			Node newNode=new Node(data);
			Node current=head;
			for(int i=0;i<pos-1;i++) {
				current=current.next;
			}
			newNode.next=current.next;
			current.next.prev=newNode;
			current.next=newNode;
			newNode.prev=current;
		}
	}
	
	public void traversal() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			Node current=head;
			while(current!=null) {
				System.out.print(current.data+"->");
				current=current.next;
			}
			System.out.println("Null");
		}
	}
	
	public void deleteBegin() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else if(head.next==null) {
			head=null;
		}
		else {
			head=head.next;
			head.prev=null;
		}
	}
	
	public void deleteEnd() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else if(head.next==null) {
			head=null;
		}
		else {
			Node current=head;
			while(current.next.next!=null) {
				current=current.next;
			}
			current.next.prev=null;
			current.next=null;
		}
	}
	
	public void deleteAtSpecific(int pos) {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else if(pos==1) {
			deleteBegin();
		}
		else if(pos==size()) {
			deleteEnd();
		}
		else if(pos<1 || pos>size()) {
			System.out.println("Invalid position");
		}
		else {
			Node current=head;
			for(int i=0;i<pos-1;i++) {
				current=current.next;
			}
			current.prev.next=current.next;
			current.next.prev=current.prev;
		}
	}
	
	public boolean search(int element) {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			Node current=head;
			while(current!=null) {
				if(current.data==element) {
					return true;
				}
				current=current.next;
			}
		}
		return false;
	}
	
	public void insertMiddle(int data) {
		int n=(size()+1)/2;
		if(n==1) {
			addbegin(data);
		}
		else if(n==size()){
			addend(data);
		}
		else if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			Node newNode=new Node(data);
			Node current=head;
			for(int i=0;i<n-1;i++) {
				current=current.next;
			}
			newNode.next=current.next;
			current.next.prev=newNode;
			current.next=newNode;
			newNode.prev=current;
		}
	}
}
public class DoublyLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		Double dll=new Double();
		dll.addend(5);
		dll.addend(10);
		dll.addbegin(1);
		dll.addbegin(0);
		dll.addend(20);
		dll.addAtSpecific(3, 1);
		dll.traversal();
		System.out.println(dll.size());
		dll.deleteBegin();
		dll.traversal();
		dll.deleteEnd();
		dll.traversal();
		dll.deleteAtSpecific(3);
		dll.traversal();
		System.out.println(dll.search(1));
		dll.insertMiddle(3);
		dll.traversal();
	}

}
