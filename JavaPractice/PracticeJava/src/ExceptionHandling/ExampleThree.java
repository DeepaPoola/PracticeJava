package ExceptionHandling;

public class ExampleThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String name=null;
			
			try {
				System.out.println(name.length());
			}
			finally {
				System.out.println("null exception");//it is exceuted with exception error message
			}

	}

}
