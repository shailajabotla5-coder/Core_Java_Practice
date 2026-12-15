package Exception_Handling;

import java.io.FileReader;

public class checked_exception {

	public static void main(String[] args) {
		//1.file not found exception
		try {
			FileReader fr=new FileReader("abc.txt");
		}catch(Exception e) {
			System.out.println("file not found");
		}
		//2.class not found exception
		try {
			Class.forName("student");
		}
		catch(Exception e) {
		System.out.println("class not found");	
		}
		//3.InterruptedException
		try {
			Thread.sleep(3000);
		}
			catch(Exception e) {
				System.out.println("Thread interrupted");
			}
			
			System.out.println("program completed");
			}
		
	}


