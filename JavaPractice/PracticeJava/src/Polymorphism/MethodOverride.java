package Polymorphism;

 class MethodOne {
	
	void add(int a,int b) {
		System.out.println("parent method one class");
		System.out.println("a:"+a+ "b:"+b);
	}

}

class MethodTwo extends MethodOne{
	void add(int a, int b) {
		super.add(4, 5);
		System.out.println("child method Two class");
		System.out.println("a:"+a+ "b:"+b);
	}
}

class MethodThree extends MethodOne{
	void add(int a, int b) {
		System.out.println("child method Three class");
		System.out.println("a:"+a+ "b:"+b);
	}
}

public class MethodOverride{
	public static void main(String args[]) {
		
//		MethodOne m1 = new MethodOne();
//		MethodTwo m2= new MethodTwo();
//		m1.add(10,20);
//		m2.add(1, 2);
		
		MethodOne m;
		m= new MethodTwo();
		m.add(1, 2);
		
		m= new MethodThree();
		m.add(10,20);
		
		m=new MethodOne();
		m.add(2, 3);
	}
}
