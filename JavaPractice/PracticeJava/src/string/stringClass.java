package string;

public class stringClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="hello";
		String s1="hello";
		String s2=new String("hello");
		String s3=new String("hello");
		
		
		System.out.println(s);
		System.out.println(s==s1);
		System.out.println("equals"+s.equals(s1));
		System.out.println(s==s2);
		System.out.println(s2==s3);//address comparision
		System.out.println("equals of refernce"+" "+s2.equals(s3));//content comparision
		
		//== :- content comparision for primitive and address comparision for new keyword
		//equals :- content comparion for both
		
		s1.concat("world");
		System.out.println(s1);
		String s4=s1.concat("world");
		System.out.println(s4);

	}

}
