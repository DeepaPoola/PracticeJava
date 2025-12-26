package collectionMap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LinkedHashMapEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashMap<Integer,String> lhm=new LinkedHashMap<>();
		
		lhm.put(2, "two");
		lhm.put(1, "one");
		lhm.put(3, "three");
		lhm.put(null, null);
		lhm.put(null, "four");
		lhm.put(5, null);
		System.out.println(lhm);
		
		Iterator<Integer> k=lhm.keySet().iterator();
		Iterator<String> i= lhm.values().iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		for(Map.Entry<Integer,String> entries : lhm.entrySet()) {
			System.out.println("keys: "+ entries.getKey()+"values: "+entries.getValue());
		}
		
		System.out.println("***reverse Order***");

		List<Map.Entry<Integer,String>> entry= new ArrayList<>(lhm.entrySet());
		Collections.reverse(entry);
		System.out.println("Reverse order");
		for(Map.Entry<Integer, String> map:entry) {
			System.out.println("Keys: "+map.getKey() +" values: "+map.getValue());
		}
		


	}

}
