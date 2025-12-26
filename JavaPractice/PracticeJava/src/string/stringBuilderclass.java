package string;

public class stringBuilderclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StringBuilder s=new StringBuilder();
		StringBuffer s1=new StringBuffer();
		s1.append("welcome");
		System.out.println(s.capacity());
		s.append("hello");
		s.append("world");
		System.out.println(s);
		s.append(s1);
		s.append(1);
	
		System.out.println(s);
		System.out.println(	s.charAt(0));
	    System.out.println(	s.chars());
		System.out.println(s.reverse());
		s.delete(0, 1);
		

	}

}
