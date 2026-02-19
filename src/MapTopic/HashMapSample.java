package MapTopic;

import java.util.HashMap;
import java.util.Map;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class HashMapSample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("HashMap Sample");
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(101, "Tara");
		map.put(102, "Arun");
		map.put(103, "Raja");
		map.put(null, "Rani");
		map.put(104, null);
		map.put(106, null);
		map.put(105, null);
		map.put(105, "Leema");
		map.put(null, "Tarun");

		System.out.println(map);
		
		// Get the size of the map
		
		System.out.println(map.size());
		System.out.println(map.containsKey(101));
		System.out.println(map.containsValue("Tara"));
		
		//To print the element of HashMap
		
		for(Map.Entry<Integer, String> entry : map.entrySet()) {
			System.out.println(entry.getKey()+" : "+ entry.getValue());
		}
		
		//Using for each
		for(Integer set : map.keySet()) {
			System.out.println(set);
		}
		System.out.println();
		
		// HashTable 
		System.out.println("HashTable Sample");
		Hashtable<String, Double> table = new Hashtable<String, Double>();
	
		table.put("Maths", 92.1);
		table.put("English", 89.2);
		table.put("Tamil", 34.1);
		//table.put(null, null); can't put null key or value in the table
		
		System.out.println(table);
		
		System.out.println();
		
		System.out.println("LinkedHashMap Sample");
		
		LinkedHashMap<String, Integer> link = new LinkedHashMap<String, Integer>();
		
		
		link.put("notebook", 20);
		link.put("pen", 10);
		link.put(null, null);
		link.put("pen",	20);
		link.put("bottel", null);
		link.put(null, 30);
		
		System.out.println(link);
		
		System.out.println();
		
		System.out.println("Tree Map Sample");

		TreeMap<String, Integer> tree = new TreeMap<String, Integer>();
		
		
		tree.put("notebook", 20);
		tree.put("pen", 10);
		//tree.put(null, null);
		tree.put("pen",	20);
		tree.put("bottel", null);
		//tree.put(null, 30);
		
		//Tree cannpt have null key but can have multiple null value
		
		System.out.println(tree);
	}

}
