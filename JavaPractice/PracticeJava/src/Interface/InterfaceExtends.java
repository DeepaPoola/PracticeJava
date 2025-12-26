package Interface;

 interface InterfaceOne {
	
	int a=10;//public static final variable
	
	void m1();

	default void m2() {
		System.out.println("m2 method");
	}

}


class InterfaceExtends implements InterfaceOne{
	public static void main(String []args) {
		InterfaceExtends i = new InterfaceExtends();
		i.m1();
		i.m3();

		
	}
	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println(a);
		
	}

	public void m3() {
		// TODO Auto-generated method stub
		System.out.println("m3");
		
	}
	
}
