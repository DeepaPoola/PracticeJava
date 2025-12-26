package wrapper;

public class ExampleOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i=10; //primitive type
		Integer wrapperInt= i; //auto-boxing
		
		System.out.println(wrapperInt);
		
		Integer wrapperi =20;
		int j=wrapperi;//un-boxing
		
		System.out.println(wrapperInt);

		String numberString="123";
		System.out.println(numberString.getClass().getName());//getclass cannot apply on primitive data type of int;
		int parseInt= Integer.parseInt(numberString);
      System.out.println(((Object)parseInt).getClass().getName());	
      
		System.out.println(wrapperInt.getClass().getName());//getclass cannot apply on primitive data type of int;


		
		

	}

}
