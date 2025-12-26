package variable;

public class instance {
	int a=10;
	void message() {
		System.out.println("Welcome");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	instance i= new instance();
	instance i1=new instance();
	i1.a=11;
		System.out.println(i.a);
		System.out.println(i1.a);
		System.out.println(i.a);
		i.message();
		i1.message();

	}

}
