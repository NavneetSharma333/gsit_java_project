package day_2;

public class Program5_elseIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age=18;
		char gender = 'F';
		if (age>=18)
		{	
			System.out.println("Congrats on your first vote");
			if(gender=='M')
				System.out.println("Do vote boy");
			else
				System.out.println("Do vote girl");		
		}	
		else if (age>=18)
			System.out.println("You must votes");
		else 
			System.out.println("you cannot vote");
		

		
	}

}
