package Interface;

interface InterfaceTwo{
	int a=10;//public , static ,final by default
	static int b=20;
	final int c=30;
	void m1();
	default void m2() {
		m4();
		m5();
		System.out.println("m2 default method");
	}
	static void m3() {
		m5();
		System.out.println("m3  static method");
	}
	private void m4() {
		System.out.println("m4 private method");
	}
	private static void m5() {
		System.out.println("m5 private static method");
	}
	
}

public class Secondclass implements InterfaceTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Secondclass s = new Secondclass();
		s.m2();
		InterfaceTwo.m3();
		
		s.m1();
		System.out.println(s.a);
		System.out.println(s.b);
		System.out.println(s.c);
		
		
	}

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println("extended class m1 method");
		
	}
	
	public  void m2() {
		InterfaceTwo.super.m2();
		System.out.println("extended class m2 method");
		
	}
	

}
