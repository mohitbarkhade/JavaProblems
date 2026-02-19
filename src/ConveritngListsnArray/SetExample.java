package ConveritngListsnArray;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashSet<String> set = new HashSet<String>();
		set.add("One");
		set.add("Two");
		set.add("Three");
		set.add("Four");
		set.add("Four");
		
		Iterator<String> itr = set.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		System.out.println("Linked HashSet");
		
		LinkedHashSet<String> set1 = new LinkedHashSet<String>();
		set1.add("One");
		set1.add("Two");
		set1.add("Three");
		set1.add("Four");
		set1.add("Four");
		
		Iterator<String> itr1 = set1.iterator();
		
		while(itr1.hasNext()) {
			System.out.println(itr1.next());
		}
		
		System.out.println("Tree Set");
		
		TreeSet<String> set2 = new TreeSet <String>();
		set2.add("One");
		set2.add("two");
		set2.add("Three");
		set2.add("four");
		set2.add("Four");
		
		Iterator<String> itr2 = set2.iterator();
		
		while(itr2.hasNext()) {
			System.out.println(itr2.next());
		}
		
		System.out.println("Set to List");
		
		ArrayList<String> lst = new ArrayList<String>(set);
		
		for(int i=0; i<lst.size(); i++) {
			System.out.println(lst.get(i));
		}
	}

}
