package collectionMap;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashTableEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Map<String,Integer> hs= new Hashtable<>();
		Hashtable<String,Integer> hs= new Hashtable<>();

		hs.put("one",1);
		hs.put("three", 3);
		hs.put("two", 2);
		System.out.println(hs);
		System.out.println(hs.keySet());
		System.out.println(hs.values());
		System.out.println(hs.entrySet());
		System.out.println(hs.containsKey("one"));
		System.out.println(hs.get("one"));
		System.out.println("****Iterator****");
		
		Iterator<Map.Entry<String, Integer>> i = hs.entrySet().iterator();
		Iterator<String> i1=hs.keySet().iterator();
		while(i.hasNext()) {
//			System.out.println(i.next());
			Map.Entry<String, Integer> entry= i.next();
			System.out.println("key: "+entry.getKey()+ " value: "+entry.getValue());
		}
		System.out.println("****Enumeration****");
		Enumeration<String> k=hs.keys();
		Enumeration<Integer> e = hs.elements();//values
		while(k.hasMoreElements()) {
//			System.out.println(e.nextElement());
			String key = k.nextElement();
			Integer value = hs.get(key);
			System.out.println("key: " + key + "value :"+ value);
		}
        
	}

}
