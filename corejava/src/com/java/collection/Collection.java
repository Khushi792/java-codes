package com.java.collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println(list);
        
   LinkedList <Integer> l=new LinkedList<>();
   l.add(10);
   l.addFirst(20);
   l.addLast(40);
   System.out.println(l);
   l.removeFirst();
   System.out.println(l);
   
   Queue<Integer>q=new PriorityQueue<>();
   q.offer(45);
   System.out.println(q);
   System.out.println(q.peek());
   
   
	}
}
