package Array;

import java.util.Scanner;

public class ArraySample {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter you name");
		String name = sc.next();
		System.out.println("Your name is "+name);
		
		System.out.println("Enter you age");
		int age = sc.nextInt();
		System.out.println("Your age is "+age);
		
		System.out.println("Enter array size");
		int size = sc.nextInt();
				
		int[] arr = new int[size];
		
			int i = 1;
			arr[i] = sc.nextInt();

		for(i=0; i < arr.length; i++){
			System.out.println(arr[i]);
		}
		System.out.println();
		for(int num : arr) {
			System.out.println(num);
		}
	}
}
