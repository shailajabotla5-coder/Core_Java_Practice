package Exception_Handling;

public class Un_checked_Exception {

	public static void main(String[] args) {
		
		
		try {
		int a=100;
		int b=50;
		
		int result=a/b;
		
		System.out.println(result);
	
		}
		catch(ArithmeticException e) {
			System.out.println("canot divided by zero");
		}
		System.out.println("contineos");	
		
	}
	
	}

