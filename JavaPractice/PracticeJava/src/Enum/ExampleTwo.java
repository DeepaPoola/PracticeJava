package Enum;

enum Gender1{
	MALE,FEMALE,OTHER
}

public class ExampleTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Gender1[] g= Gender1.values();
		for(Gender1 i :g) {
			System.out.println(i.ordinal());
			System.out.println(i);

		}

	}

}
