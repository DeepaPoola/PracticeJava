package collectionMap;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		TreeMap<String,Integer> tm=new TreeMap<>(
//				(s1,s2)-> {
//			int cmp=Integer.compare(s1.length(), s2.length());
//			if(cmp==0) {
//				return s1.compareTo(s2);
//			}
//			return cmp;
//				});//custom order
//		TreeMap<Integer,String> tm=new TreeMap<>();//sorted order for key integer only
		TreeMap<String, Integer> tm = new TreeMap<>(Comparator.reverseOrder());//for Integer values 

//		tm.put(3,"three");
//		tm.put(1,"one");
//		tm.put(4,"four");
//		tm.put(2,"two");
//		System.out.println(tm);	
		tm.put("three",3);
		tm.put("one",1);
		tm.put("four",4);
		tm.put("two",2);
		tm.put("six", null);
		System.out.println(tm);	
		

	}

}
