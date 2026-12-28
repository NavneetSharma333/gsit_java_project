package JavaAssignments.Daily;

public class WhileLoop_task281226 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// table of 2 with while loop
		int i=1;
		while (i<=10)
		{
			System.out.println("2 x " + i + " = " + (2*i));
			i++;		
		}
		
		// reverse count with while loop from 10 to -1
		int r = 10;
		System.out.println("\nHere is the reverse count");
		while (r >= -1)
		{
			System.out.print(r + " ");
			r= r-1;
		}
		
		// Print A to E alphabet as Aa, Bb
		char upper = 'A';
		char lower = 'a';
		System.out.println("\n\nHere is the output of small and big alphabet:");
		while (upper <= 'E')
		{
			System.out.println(upper + "" + lower);
			upper++;
			lower++;
		}
		
		// sum of first 10 natural numbers
		int number=0;
		int sum = 0;
		System.out.println("\nHere is the sum of first 10 natural numbers");
		while (number <=10)
		{
			sum = sum + number;
			number++;
		}
		System.out.println("Sum is: " + sum);
		
		// print factorial of 7 1*2*3*4*5*6*7=Y
		
		
		
		
		// print factors of 12: 1,2,3,4,6,12,
		
	}

}
