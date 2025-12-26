package collectionset;

import java.util.*;

public class HashSetEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		Set<String> set= new HashSet<>();
		 set.add("banana");
		 set.add("apple");
		 set.add("Orange");
		 set.add("banana");
		 set.add("kiwi");
		 set.add(null);
		 
		 System.out.println(set);
		System.out.println(set.contains("apple"));
		set.remove("banana");
		System.out.println(set.size());
		 System.out.println(set);
		 
		 Iterator<String> i=set.iterator();
		 while(i.hasNext()) {
			 System.out.println(i.next());
		 }
	}

}
