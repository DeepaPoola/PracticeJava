package collectionMap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class HashMapEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String> hm = new HashMap<>();
		Map<Integer,String> m =new HashMap<>();
		
		hm.put(2,"two");
		hm.put(1, "one");
		hm.put(3, "three");
		hm.put(null, null);
		hm.put(null, "four");
		hm.put(5, null);
		
		System.out.println(hm);
		System.out.println(hm.entrySet());
		hm.replace(1, "one1");
		hm.replace(3, "three", "three3");
		System.out.println(hm);
	    System.out.println("keys: "+hm.keySet());
	    System.out.println("values: "+hm.values());
		
		Iterator<String> i =hm.values().iterator();
		Iterator<Map.Entry<Integer, String>> i1= hm.entrySet().iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		while(i1.hasNext()) {
			Map.Entry<Integer, String> entry=i1.next();
			System.out.println("keys "+ entry.getKey()+"values " + entry.getValue());
		}
		
		//reverse order
		List<Map.Entry<Integer,String>> entry= new ArrayList<>(hm.entrySet());
		Collections.reverse(entry);
		System.out.println("Reverse order");
		for(Map.Entry<Integer, String> map:entry) {
			System.out.println("Keys: "+map.getKey() +" values: "+map.getValue());
		}
	}

}

//A HashMap has no ordering at all, so you cannot “reverse” it directly.
//But you can reverse the iteration order by converting entries to a list:
//Hashtable is also unordered, so the same logic applies:


