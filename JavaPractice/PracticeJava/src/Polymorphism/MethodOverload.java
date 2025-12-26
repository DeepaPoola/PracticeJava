package Polymorphism;

public class MethodOverload {
	
	void add(int a) {
		System.out.println(a);
	}
	void add(int a,int b) {
		System.out.println("a:"+a+"b:"+b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       MethodOverload m= new MethodOverload();
       m.add(10);
       m.add(10,20);
	}

}
