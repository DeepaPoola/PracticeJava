package ExceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class ExampleFive {
	
	static void readFile(String fileName) throws IOException {
		FileReader file=new FileReader(fileName);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			readFile("test.txt");
		}
		catch(IOException e) {
			System.out.println("file not found :"+e.getMessage());
		}

	}

}
