package java8;

@FunctionalInterface
interface FunctionInterface2{
	void add(int a,int b);
	static void sub() {
		System.out.println("substraction");
	}
	default void display() {
		System.out.println("display method");
	}
}

public class FunctioalInterfaceEx2{
	 void multiply() {
			System.out.println("multiplication");
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FunctionInterface2 func=(a,b)->
		{
			System.out.println("addition:"+(a+b));
			System.out.println("Addition Method");
		};
		func.add(10, 20);
		
		func.display();
		FunctionInterface2.sub();
		FunctioalInterfaceEx2 obj= new FunctioalInterfaceEx2();
		obj.multiply();
		
		
	}

}
