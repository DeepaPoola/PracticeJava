package collectionList;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListtwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       ArrayList<Integer> al= new ArrayList<>();
       al.add(50);
       al.add(30);
       al.add(10);
       al.add(40);
       al.add(20);
       System.out.println(al);
//       Collections.sort(al);
       Collections.shuffle(al);

       // Option 2: Using List.sort with a lambda
//       al.sort((o1, o2) -> o1 - o2);

       System.out.println(al); 
       
       for(Object val:al) {
    	   System.out.println(val);
       }
       for(int i =0;i<al.size();i++) {
    	   System.out.println(al.get(i));
       }
       
       
       
	}

}
