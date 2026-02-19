package Stack;

import java.util.Stack;

public class StackExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stack<String> stk = new Stack<String>();
		
		//to add
		stk.push("apple");
		stk.push("orange");
		stk.push("banana");
		stk.push("grapes");
		
		System.out.println("Stack" +stk);
		
		//to remove last element
		stk.pop();
		System.out.println(stk);
		
		//to give the last element
		System.out.println(stk.peek());
		
		//to give the index location
		int location = stk.search("orange");
		System.out.println(location);
		
		//in stack index starts with 1.
	}

}
