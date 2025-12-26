package collectionset;

import java.util.*;

public class LinkedHashSetEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Integer> lset=new LinkedHashSet<>();
		lset.add(40);
		lset.add(20);
		lset.add(10);
		lset.add(30);
		lset.add(null);
		System.out.println(lset);
		System.out.println(lset.isEmpty());
		

	}

}
