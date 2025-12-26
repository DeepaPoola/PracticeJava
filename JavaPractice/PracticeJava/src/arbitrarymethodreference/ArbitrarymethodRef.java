package arbitrarymethodreference;

import java.util.Arrays;

public class ArbitrarymethodRef {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String [] values= {"java","react","arithmetic","python","redux","springboot","microservices"};
		Arrays.sort(values,String::compareToIgnoreCase);
		
		for(String str: values) {
			System.out.println(str);
		}
	}

}
