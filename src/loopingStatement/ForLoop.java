package loopingStatement;

public class ForLoop {

	public static void main(String[] args) {
		// Print Numbers from 1 to 10
		for (int i=1; i<=10; i++) {
			System.out.print(i+ " ");
		}
		System.out.println("End of Increment");
		for (int i=10; i>=1; i--) {
			System.out.print(i+ " ");
		}
		System.out.println("End of Decrement");

	}

}
