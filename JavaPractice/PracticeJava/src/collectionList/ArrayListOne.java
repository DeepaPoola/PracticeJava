package collectionList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArrayListOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> ls=new ArrayList<>();
		List<String> ls1=List.of("one","two","three");
		ls.add("hi");
		ls.add("hello");
		ls.add("world");
//		ls.remove(0);
		System.out.println(ls);
		System.out.println(ls1);
		System.out.println(ls.get(1));
		ls.set(2, "welcome");
		System.out.println(ls);
        System.out.println(ls.size());
        System.out.println(ls.isEmpty());
        System.out.println(ls.contains("welcome"));
//        Collections.sort(ls);
        ls.sort((o1, o2) -> o1.compareTo(o2));
//    	System.out.println(ls);
    	
    	Iterator i= ls.iterator();
    	
    	while(i.hasNext()) {
    		System.out.println(i.next()+" ");
    	}
	}

}

//maintain insertion order