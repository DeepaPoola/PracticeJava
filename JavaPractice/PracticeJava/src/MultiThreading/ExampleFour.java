package MultiThreading;

public class ExampleFour {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable r = new Runnable() {

			@Override
			public void run() {
				// TODO Auto-generated method stub
				System.out.println("Runnable Thread");
			}
			
		};
		Thread t = new Thread(r);
		t.start();

	}

}
