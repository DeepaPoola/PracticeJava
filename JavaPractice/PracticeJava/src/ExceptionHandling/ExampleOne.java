package ExceptionHandling;

public class ExampleOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		
		try {
			int b=a/0;
		}
		catch(ArithmeticException e) {
			System.out.println(" Arithmetic exception");
		}
		catch(Exception e) {
			System.out.println(" exception");
		}

	}

}
