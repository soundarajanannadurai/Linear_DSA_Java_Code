package com.circular_appln;

import java.util.*;

//circular linked list
class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class circular_list{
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
		int s=0;
		Node current=head;
		do {
			s++;
			current=current.next;
		}while(current!=head);
		return s;
	}
	
	public void addbegin(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			newNode.next=head;
		}
		else {
			newNode.next=head;
			Node current=head;
			while(current.next!=head) {
				current=current.next;
			}
			current.next=newNode;
			head=newNode;
		}
	}
	
	public void addEnd(int data) {
		if(isEmpty()) {
			addbegin(data);
		}
		else {
			Node newNode=new Node(data);
			newNode.next=head;
			Node current=head;
			while(current.next!=head) {
				current=current.next;
			}
			current.next=newNode;
		}
	}
	
	public void traversal() {
		if(isEmpty()) {
			System.out.println("List is empty");
		}
		else {
			Node current=head;
			do {
				System.out.print(current.data+"->");
				current=current.next;
			}while(current!=head);
			System.out.println("Null");
		}
	}
	
	public void addSpecific(int data,int pos){
	    if(pos<1 || pos>size()+1){
	        System.out.println("Invalid position");
	    }
	    else if(pos==1){
	        addbegin(data);
	    }
	    else if(pos==size()+1){
	        addEnd(data);
	    }
	    else{
	        Node newNode=new Node(data);
	        Node current=head;
	        while(--pos>1){
	            current=current.next;
	        }
	        Node temp=current.next;
	        current.next=newNode;
	        newNode.next=temp;
	    }
	}
	
	public void deleteFirst(){
	    if(isEmpty()){
	        System.out.println("List is empty");
	    }
	    else{
	        Node temp=head.next;
	        Node current=head;
	        while(current.next!=head){
	            current=current.next;
	        }
	        current.next=temp;
	        head=temp;
	    }
	}
	
	public void deleteEnd(){
	    if(isEmpty()){
	        System.out.println("List is empty");
	    }
	    else if(size()==1){
	        head=null;
	    }
	    else{
	        Node current=head;
	        while(current.next.next!=head){
	            current=current.next;
	        }
	        current.next=head;
	    }
	}
	
	public void deleteSpecific(int pos){
	    if(pos<1 || pos>size()){
	        System.out.println("Invalid position");
	    }
	    else if(pos==1){
	        deleteFirst();
	    }
	    else if(pos==size()){
	        deleteEnd();
	    }
	    else{
	        Node current=head;
	        while(--pos>1){
	            current=current.next;
	        }
	        current.next=current.next.next;
	    }
	}
	
	public boolean search(int element){
	    if(isEmpty()){
	        System.out.println("List is empty");
	    }
	    Node current=head;
	    do {
	        if(current.data==element){
	            return true;
	        }
	        current=current.next;
	    }while(current!=head);
	    return false;
	}
}

public class List {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		circular_list csll=new circular_list();
		csll.addEnd(5);
		csll.addEnd(10);
		csll.addbegin(2);
		csll.traversal();
		System.out.println(csll.size());
		csll.addSpecific(7,3);
		csll.traversal();
		csll.deleteFirst();
		csll.traversal();
		csll.deleteEnd();
		csll.addEnd(10);
		csll.addEnd(15);
		csll.traversal();
		csll.deleteSpecific(3);
		csll.traversal();
		System.out.println(csll.search(15));
	}

}

