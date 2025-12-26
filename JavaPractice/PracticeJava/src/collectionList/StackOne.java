package collectionList;

import java.util.Collections;
import java.util.Stack;
import java.util.Vector;

public class StackOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> st = new Stack<>();
		System.out.println(st.capacity());
		st.addElement(10);
		st.add(30);
		st.add(20);
		System.out.println(st.lastElement());
       System.out.println(st);
       Collections.sort(st);
       System.out.println(st);
       System.out.println("stack capacity"+st.capacity());
       
       Vector<String> vr=new Vector<>(); 
       System.out.println("Vector capacity"+vr.capacity());
       
       vr.add("Hi");
       vr.add("hello");
       vr.add("welcome");
       System.out.println(vr);
       
       Collections.reverse(vr);
       System.out.println(vr);
//       Collections.sort(vr);
       vr.sort((o1,o2)->o1.compareTo(o2));
       System.out.println(vr);
     
       
       
	}

}
