package JavaAssignments.Weekly;

public class largestNumberAssignment25to271226 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Finding the largest number from given three numbers
		int first = 25;
		int second = 48;
		int third = 36;
		
		if (first > second) 
			{
			if (first > third)
				{
				System.out.println("The largest number is first: " + first);
				}
			else 
				{
				System.out.println("The largest number is third: " + third);
				}
			}
		else 
			{
			if (second > third)
				System.out.println("The largest number is second: " + second);
			else 
				System.out.println("The largest number is 3rd: " + third);
			}
		
	}

}
