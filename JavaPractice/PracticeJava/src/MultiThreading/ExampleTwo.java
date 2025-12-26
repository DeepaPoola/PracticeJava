package MultiThreading;

class MyRunnable implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("runnable thread"+Thread.currentThread().getName());
		
	}
	
}

public class ExampleTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyRunnable m = new MyRunnable();
//		Thread m1=new Thread(m,"thread 1");
		Thread m1=new Thread(m);
		m1.setName("my thread");
		m1.start();

	}

}
