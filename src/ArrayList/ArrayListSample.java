package ArrayList;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class ArrayListSample {

	public static void main(String[] args) {
		
		//Creating array list
		ArrayList<Object> names = new ArrayList<Object>();

		//Adding the elements
		
		names.add("Arun");
		names.add("Divya");
		names.add("Neha");
		names.add("Tarun");
		names.add(100);
		names.add(100);
		
		System.out.println("Direct Print");
		
		System.out.println(names);
		
		//Printing using for loop
		System.out.println("---Using for loop---");
		
		for(int i=0; i<names.size(); i++) {
			System.out.println(names.get(i));
		}
		
		//Printing using for each loop
		//System.out.println("---Using For each loop---");
		
		for(Object name: names){
			System.out.println(name);
		}
		
		//Printing using iteration
		System.out.println("---Using Iteration---");
		Iterator <Object> itr = names.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		//Access the element
		
		System.out.println("Get and Set");
		
		System.out.println("Before : " +names.get(1));
		
		names.set(1, "Varsha");
		
		System.out.println("After : " +names.get(1));

		// sorting
		
		System.out.println("Sorting");
		
		System.out.println("Before sorting" +names);
		
		//Collection.sort(names);
		// can't use using object class have to use string 
		
		System.out.println("After sorting" +names);

	}

}
