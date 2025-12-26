package MethodRefernces;

public class MethodRef {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ConvertUpperCaseMethodRef upper=(value)->{
			
			return value.toUpperCase();
		};
		System.out.println(upper.convertToUpperCase("Method Reference"));
		
		//re-using/executing a pre-defined method from string class
		//assigning that method reference of class
		//classname/instance reference :: methodname
		ConvertUpperCaseMethodRef uppercase=String::toUpperCase;
		System.out.println(upper.convertToUpperCase("Method Reference"));
	}

}
