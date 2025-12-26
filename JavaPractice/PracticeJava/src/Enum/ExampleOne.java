package Enum;

enum Gender{
	MALE,FEMALE,OTHER;
}

public class ExampleOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Gender g = Gender.MALE;
		switch(g) {
		case MALE:
			System.out.println("Male");
			break;
		case FEMALE:
			System.out.println("FeMale");
			break;
		default:
			System.out.println("Other");
			break;

		
		}

	}

}
