package loopingStatement;

public class PatternProblem {

	public static void main(String[] args) {
		// Print 11111 in 5 rows
		System.out.println("New Pattern-1");
		for (int row=1; row<=5; row++) {
			for (int col=1; col<=5; col++)
		
			System.out.print(1+ " ");
	
		System.out.println();
		}
		// Print increment value in 5 rows
		System.out.println("New Pattern-2");
		int num = 1;
		for (int row=num; row<=3; row++) {
			for (int col=num; col<=7; col++)
				if(col==7) {
					System.out.print(col);
				}
				else {
					System.out.print(col +" ");
				}
	
		System.out.println();
		}
		// Print decrement value in 5 rows
				System.out.println("New Pattern-3");
				//int num = 25;
				for (int row=num; row<=5; row++) {
					for (int col=num; col<=5; col++)
						if(col==25) {
							System.out.print(num);
						}
						else {
							System.out.print(num+" ");
						}
					num++;
			
				System.out.println();
				}
				// Print 
				System.out.println("New Pattern-4");
				int num2 = 25;
				for (int row=num2; row<=5; row++) {
					for (int col=num2; col<=5; col++)
						if(col==25) {
							System.out.print(num2);
						}
						else {
							System.out.print(num2+" ");
						}
					num2++;
			
				System.out.println();
	}
	}
	}
	