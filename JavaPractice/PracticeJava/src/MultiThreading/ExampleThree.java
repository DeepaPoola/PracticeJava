package MultiThreading;

public class ExampleThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Thread t = new Thread(()->{
			System.out.println("My thread"+Thread.currentThread().getName());
		}) ;
		t.setName("Thread 1");
		t.start();
		

	}

}
