package collectionQueue;

import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentLinkedQueueEx {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ConcurrentLinkedQueue<Integer> lq = new ConcurrentLinkedQueue<>();
        lq.add(30);
        lq.add(10);
        lq.add(20);
        ConcurrentLinkedQueue<Integer> lq1 = new ConcurrentLinkedQueue<>();
        lq1.offer(40);
        lq1.offer(60);
        lq1.offer(50);
       synchronized(lq1) {
    	   lq1.wait(2000);
       }
        System.out.println("lq"+lq);
        System.out.println("lq1"+lq1);
        
        ConcurrentLinkedQueue<Integer> lq2 = new ConcurrentLinkedQueue<>(lq);
        System.out.println("lq2"+lq2);
        System.out.println("lq2 size"+lq2.size());
	}

}
