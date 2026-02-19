package class9;

import java.util.Scanner;

public class Calculator {

	int num1;
	int num2;
	int result;
	
	static int num3;
	static int num4;
	static int res;
	
	// Methods
	
	public void add() {
		
		result = num1 + num2;
		System.out.println("Addition value is : " +result);
		
	}
	
	public int sub() {
		result = num1 - num2;
		return result;
		
	}
	
	public static void mul() {
		res = num3 * num4;
		System.out.println("Multiplication is "+res);
	}
	
	//Local Variable
	public void div(int a, int b) {
		 
		result = a/b;
		System.out.println("the Value fro Dic is "+result);
	}


	public static void main(String[] arg) {
		
		Calculator obj = new Calculator();
		Scanner tv = new Scanner(System.in);
		
		//Reading the value from console and storing in the variable 
		System.out.println("Enter num1:");
		obj.num1 = tv.nextInt();
		
		System.out.println("Enter num2:");
		obj.num2 = tv.nextInt();
		
		obj.add(); //calling or invoking the method
		
		obj.result = obj.sub();
		System.out.println("The sub is "+obj.result);
		
		//To call static variable and method by using class name
		
		Calculator.num3=40;
		Calculator.num4=10;
		
		Calculator.mul();
		
		//For division operation
		System.out.println("enter div1 value");
		int c = tv.nextInt();
		System.out.println("enter div2 value");
		int d = tv.nextInt();
		obj.div(c, d);
		
	}
}