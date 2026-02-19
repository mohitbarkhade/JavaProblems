package VectorList;

import java.util.Vector;

public class VectorSample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vector<String> names = new Vector<String>();
		names.add("Sumit");
		names.add("Arun");
		names.add("Divya");
		names.add("Neha");
		names.add("Tarun");
		names.add("Mohit");
		names.add("Rohit");
		
		System.out.println(names.size());
		
		names.remove(0);
		
		System.out.println("Using foe each loop");
		for(Object name: names){
			System.out.println(name);
		}
		
		System.out.println(names.get(2));
	}

}
