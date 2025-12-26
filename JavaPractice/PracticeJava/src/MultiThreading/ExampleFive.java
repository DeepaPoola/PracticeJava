package MultiThreading;

public class ExampleFive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable r=()->System.out.println("runnable thread" + Thread.currentThread().getName());
		
		Thread t = new Thread(r,"My thread");
		t.start();
		
			
		

	}

}
