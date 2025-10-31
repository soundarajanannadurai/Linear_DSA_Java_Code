package com.HandsOn1appln;
import java.util.*;

// Singly linked list
class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data=data;
		this.next=null;
	}
}
class linkedlist {
	private Node head;
	
	public boolean isEmpty() {
		if(head==null) {
			return true;
		}
		return false;
	}
	
	public int size() {
		int s=0;
		if(head==null) {
			return 0;
		}
		Node current=head;
		while(current!=null) {
			s++;
			current=current.next;
		}
		return s;
	}
	
	public void addBegin(int data) {
		Node newNode=new Node(data);
		newNode.next=head;
		head=newNode;
	}
	
	public void addEnd(int data) {
		Node newNode=new Node(data);
		if(isEmpty()) {
			head=newNode;
		}
		else {
			Node current=head;
			while(current.next!=null) {
				current=current.next;
			}
			current.next=newNode;
		}
	}
	
	public void addAtSpecific(int data,int pos) {
		Node newNode=new Node(data);
		Node current =head;
		if(pos>size()+1 || pos<1) {
			System.out.println("Incorrect Position");
			return;
		}
		else if(pos==1) {
			addBegin(data);
		}
		else if(pos==size()+1) {
			addEnd(data);
		}
		else {
			while(--pos>1) {
				current=current.next;
			}
			Node temp=current.next;
			current.next=newNode;
			newNode.next=temp;
		}
	}
	
	public void traversal() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			Node current=head;
			while(current!=null) {
				System.out.print(current.data+" -> ");
				current=current.next;
			}
			System.out.println("Null");
		}
	}
	
	public void deleteBegin() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			head=head.next;
		}
	}
	
	public void deleteLast() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			Node current=head;
			while(current.next.next!=null) {
				current=current.next;
			}
			current.next=null;
		}
	}
	
	public void deleteSpecific(int pos) {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else if(pos<1 || pos>size()) {
			System.out.println("Invalid position");
		}
		else if(pos==1) {
			deleteBegin();
		}
		else if(pos==size()) {
			deleteLast();
		}
		else {
			Node previous=null;
			Node current =head;
			for(int i=0;i<pos-1;i++) {
				previous=current;
				current=current.next;
			}
			previous.next=current.next;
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
	
	public void middle() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else if(head.next==null) {
			System.out.println(head.data);
		}
		else {
			int l=size();
			l=l/2;
			Node current=head;
			for(int i=0;i<l;i++) {
				current=current.next;
			}
			System.out.println(current.data);
		} 
	}
	
	public void removeByElement(int element) {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			Node current=head;
			if(head.data==element) {
				head=head.next;
				return;
			}
			while(current.next!=null) {
				if(current.next.data==element) {
					current.next=current.next.next;
					return;
				}
				current=current.next;
			}
			System.out.println("Element not found");
		}
	}
	
	public void reverse() {
		Node current =head;
		Node previous=null;
		while(current!=null) {
			Node temp=current.next;
			current.next=previous;
			previous=current;
			current=temp;
		}
		head=previous;
	}
	
	public boolean loop() {
		if(head==null) {
			System.out.println("List is empty");
		}
		else {
			Node slow=head;
			Node fast=head;
			while(fast!=null && fast.next!=null) {
				slow=slow.next;
				fast=fast.next.next;
				if(slow==fast) {
					return true;
				}
			}
		}
		return false;
	}
	
	public void reverseSpecific(int l,int r) {
		if(head==null || l==r) {
			return;
		}
		if(size()<r || size()<l) {
			System.out.println("Invalid size");
			return;
		}
		Node t=head;
		Node first=null;
		Node last=null;
		
		for(int i=1;i<l;i++) {
			first=t;
			t=t.next;
		}
		Node current=t;
		
		for(int i=l;i<r;i++) {
			t=t.next;
		}
		last=t.next;
		t.next=null;
		
		Node previous=null;
		while(current!=null) {
			Node temp=current.next;
			current.next=previous;
			previous=current;
			current=temp;
		}
		
		first.next=previous;
		
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=last;
	}
	
}

public class Creation {

	public static void main(String[] args) {
		linkedlist sll=new linkedlist();
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		for(int i=0;i<n;i++) {
			sll.addEnd(scan.nextInt());
		}
		sll.addEnd(10);
		sll.addBegin(5);
		sll.addEnd(15);
		sll.addEnd(25);
		System.out.println(sll.size());
		sll.addAtSpecific(20, 5);
		sll.traversal();
		sll.addEnd(30);
		sll.addEnd(40);
		sll.addEnd(50);
		sll.traversal();
		System.out.println(sll.size());
		sll.deleteBegin();
		sll.traversal();
		sll.deleteLast();
		sll.traversal();
		sll.deleteSpecific(4);
		sll.traversal();
		System.out.println(sll.search(40));
		sll.middle();
		sll.removeByElement(25);
		sll.traversal();
		//sll.reverse();
		//sll.traversal();
		System.out.println(sll.loop());
		sll.reverseSpecific(3,8);
		sll.traversal();
	}
}
