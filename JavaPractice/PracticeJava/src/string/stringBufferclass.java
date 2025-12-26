package string;

public class stringBufferclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer s= new StringBuffer("hello");
		
		System.out.println(s.capacity());
		StringBuffer s1=new StringBuffer();
		System.out.println(s1.capacity());
		
		s.append("world");
		System.out.println(s);

	}

}
