package ConveritngListsnArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Converting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String arr[] = {"Apple", "Orange", "Banana", "Grapes"};
		//Array to List
		//Using asList
		System.out.println("Using Array.asList()");
		
		List<String> asList = Arrays.asList(arr);
		
		System.out.println(asList);
		
		//Using collection.addAll
		System.out.println("Using Collection.addAll()");

		ArrayList<String> list = new ArrayList<String>();
		Collections.addAll(list, arr);
		
		System.out.println(list);
		
		//List to Array
		System.out.println("Converting List to Array");
		
		String[] array = list.toArray(new String[0]);

		System.out.println(Arrays.toString(array));

	}

}
