package MultiThreading;

class ThreadOne extends Thread{
	public void run() {
		System.out.println("Thread Runnable"+Thread.currentThread().getName());
	try {
		System.out.println("Thread enters loop"+Thread.currentThread().getName());
		System.out.println("Thread sleeping"+Thread.currentThread().getName());
		Thread.sleep(2000);
		for(int i=0;i<=5;i++) {
			System.out.println(i);
		}
	}catch(InterruptedException e) {
		 System.out.println(Thread.currentThread().getName() + " was interrupted.");	
	}
	 
	}
}

public class LifeCycleExampleOne {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ThreadOne t = new ThreadOne();
		ThreadOne t1=new ThreadOne();
		
		t.start();
		t1.start();
		
		
		

	}

}
