package MultiThreading;

 class MyThread extends Thread {
	
	 public MyThread(String name) {
		 super(name);
	 }

 public void run() {
	 System.out.println("Thread created :"+Thread.currentThread().getName());
 }
}
 
 public class ExampleOne{

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			MyThread t1=new MyThread("MyThread t1");
			t1.start();

		}
 }
 
 
