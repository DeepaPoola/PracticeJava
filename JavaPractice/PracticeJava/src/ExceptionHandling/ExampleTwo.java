package ExceptionHandling;

public class ExampleTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String name=null;
		
		try {
			System.out.println(name.length());
		}
		catch(ArithmeticException e) {
			System.out.println(" Arithmetic exception");
		}
		catch(NullPointerException e) {
			System.out.println(" NullPointer exception");
		}
		catch(Exception e) {
			System.out.println(" exception");
		}
	}

}
