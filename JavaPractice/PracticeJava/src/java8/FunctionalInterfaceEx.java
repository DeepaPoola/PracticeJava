package java8;

@FunctionalInterface
interface FunctionalInter{
	void display();
	
	static void add() {
		System.out.println("addition");
	}
	
	default void sub(int a,int b) {
		System.out.println(a-b);
	}
}

public class FunctionalInterfaceEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FunctionalInter inter=()->System.out.println("This is Functional Interface");
		inter.display();
		FunctionalInter.add();
		inter.sub(10, 6);

	}

}
