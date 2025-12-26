package variable;

public class Static {
	
	static int a=10;
	static void show() {
		System.out.println("show");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Static s = new Static();
		s.show();
		Static.show();
		System.out.println(a);
		show();
		System.out.println(Static.a);

	}

}
