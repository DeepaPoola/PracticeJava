package collectionQueue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class ArrayDeQueueEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Deque<Integer> d= new ArrayDeque<>();
		Queue<Integer> ad=new ArrayDeque<>();
		d.add(40);
		d.add(20);
		d.add(10);
		d.add(30);
		d.add(50);
		System.out.println(d);
		System.out.println(d.getLast());
		System.out.println(d.peek());
		System.out.println(d.poll());
		System.out.println(d.offer(40));
		System.out.println(d.pollFirst());
		System.out.println(d.pollLast());

	}

}
