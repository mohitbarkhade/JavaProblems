package class9;

public class SwitchCase {

	public static void main(String[] args) {
		int DayOfWeek = 3;
		java.lang.String DayName = null;
		
		//Can also make character by using "char DayOfWeek = 'a' and case a,b,c"
		switch(DayOfWeek) {
		
		case 1:
			DayName = "Monday";
		break;
			
		case 2:
			DayName = "Tuesday";
		break;
		
		case 3:
			DayName ="Wednesday";
		break;
		
		default:
			DayName = "Unknown";
		break;
		}
		System.out.println(DayName);
	}
}