package collectionList;

import java.util.LinkedList;
import java.util.List;

public class LinkedListOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> ls= new LinkedList<>();
		ls.add(30);
		ls.add(20);
		ls.add(40);
		ls.add(10);
		ls.addFirst(50);
		ls.addLast(60);
		System.out.println(ls);
		ls.removeFirst();
		System.out.println(ls);
		

	}

}
