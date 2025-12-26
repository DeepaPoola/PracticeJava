package ExceptionHandling;

public class ExampleFour {

	public static void main(String[] args) throws MyException{
		// TODO Auto-generated method stub
		 String name="hello";
		 int a=10;
			
			
			if(a/1==10) {
				System.out.println(a);
				throw new MyException("custom Exception");
			}
//			try {
//				System.out.println(a/1);
//				throw new MyException("custom Exception");
//			}
//			catch(MyException e) {
//				System.out.println(e);
//			}
//			if(name.length() ==5) {
//				System.out.println(name.length());
//				throw new NullPointerException("it is null pointer exception");
//			}
		

	}

}
