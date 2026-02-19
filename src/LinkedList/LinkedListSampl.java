package LinkedList;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

public class LinkedListSampl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LinkedList<String> names = new LinkedList<String>();
		names.add("Sumit");
		names.add("Arun");
		names.add("Divya");
		names.add("Neha");
		names.add("Tarun");
		names.add("Mohit");
		names.add("Rohit");
		
		System.out.println("Sorting");
		
		System.out.println("Before sorting" +names);
		
		Collections.sort(names);
		// can't use using object class have to use string 
		
		System.out.println("After sorting" +names);
		
		names.removeFirst();
		names.removeLast();
		System.out.println(names);
		
		names.remove(0);
		
		System.out.println(names);

	}

}
