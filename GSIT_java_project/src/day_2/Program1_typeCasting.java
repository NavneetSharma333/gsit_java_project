package day_2;

public class Program1_typeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// implicit typecasting or upcasting
		int num=10;
		float marks=num;
		System.out.println(marks);
		
		long phoneNumber = num;
		System.out.println(phoneNumber);
		
		// downcasting or explicit casting
		float salary=105.5099F;
		int data=(int)salary;
		System.out.println("Here is the int from float: " + data);
		
		//boolean result=true;
		//int level=(int)result;
			
		long bankAccountNumber=9823793873857L;
		int data2=(int)bankAccountNumber;
		System.out.println(data2);
		
		int value = 75;
		char alpha = (char) value;
		System.out.println(alpha);
		
			

	}

}
