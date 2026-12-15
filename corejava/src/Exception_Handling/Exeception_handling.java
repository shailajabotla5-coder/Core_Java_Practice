package Exception_Handling;

import java.util.Scanner;

public class Exeception_handling {

	private static final String Interger = null;

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("enter first number:");
			String s1= sc.next();
			System.out.println("enter second number:");
			String s2=sc.next();
			int a=Integer.parseInt(s1);
			int b=Integer.parseInt(s2);
			int result=a/b;
			System.out.println("Division="+result);
			int arr[]= {10,20,30,40,50};
			System.out.println("enter array index:");
			int index=sc.nextInt();
			System.out.println("array element="+arr[index]);
		}
			catch(ArithmeticException e) {
				System.out.println("can not divided by zero");
				
			}
		catch(ArrayIndexOutOfBoundsException  e) {
			System.out.println("array index is invalid");
			
		}catch(NumberFormatException e) {
			System.out.println("please enter valid numbers");
		}
	}

}
