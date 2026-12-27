package JavaAssignments.Weekly;

public class uppercaseLowercaseAssignment25to271226 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	 //checking an uppercase or lowercase English alphabet using ASCII ranges and if-else statements
		char alpha = 'G';
		int num =alpha;
		System.out.println(num + " is the ASCII value of G");
		
		if (alpha > 'A') {
			if (alpha < 'Z')
				System.out.println(alpha + " is an Upper-case letter");
			else
				System.out.println(alpha + " is not English alphabet");						
				}
		else 
			{
			if (alpha > 'a') {
				if (alpha < 'z')
					System.out.println(alpha + " is a Lower-case letter");
				else
					System.out.println(alpha + " is not an English alphabet");
				}
				
			}
					
	}

}
