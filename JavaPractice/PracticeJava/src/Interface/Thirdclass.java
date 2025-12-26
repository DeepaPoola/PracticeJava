package Interface;

interface InterOne{
	
	int a=10;
	void m1();
	default void m2() {
		System.out.println("default m2 from InterfaceOne");
	}
	static void m3() {
		System.out.println("static m3 from InterfaceOne");
	}
}

interface InterTwo{
	int a=11;
	void m1();
	default void m2() {
		System.out.println("default m2 from InterfaceTwo");
	}
	static void m3() {
		System.out.println("static m3 from InterfaceTwo");
	}
}


public class Thirdclass implements InterOne, InterTwo{

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println(" m1 method ");
		
	}

	@Override
	public void m2() {
		// TODO Auto-generated method stub
		InterOne.super.m2();
		InterTwo.super.m2();
	}
	
	public void m3() {
		InterOne.m3();
		InterTwo.m3();
	}
	public static void main(String args[]) {
		Thirdclass t = new Thirdclass();
		t.m1();
		t.m2();
		t.m3();
		InterOne.m3();
		System.out.println(InterOne.a);
		System.out.println(InterTwo.a);
	}
	
}