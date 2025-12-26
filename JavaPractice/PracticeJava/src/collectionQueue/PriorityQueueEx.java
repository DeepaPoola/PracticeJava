package collectionQueue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

class Task{
	int priority;
	String name;
	
	Task(String name,int priority){
		this.name=name;
		this.priority=priority;
	}
}

public class PriorityQueueEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<Integer> pr= new PriorityQueue<>();
		Queue<Integer> q=new PriorityQueue<>(Comparator.reverseOrder());
		pr.add(10);
		pr.add(50);
		pr.add(30);
		pr.add(20);
		System.out.println(pr.peek());
		System.out.println(pr);
//		while(!pr.isEmpty()) {
//			System.out.println(pr.poll());//removes element
//		}
		q.addAll(pr);
		System.out.println(q);
		
				
		PriorityQueue<Task> pr1=new PriorityQueue<>((t1,t2)->Integer.compare(t1.priority, t2.priority));

       pr1.add(new Task("Medium",2));
       pr1.add(new Task("High",1));
       pr1.add(new Task("Low",3));
       
       while(!pr1.isEmpty()) {
       System.out.println(pr1.poll().name);
       }
       
	}

}
