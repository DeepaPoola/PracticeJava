package Array;

public class One {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4,5};
		for(int i=0;i<=a.length-1;i++) {
		
		System.out.println(a[i]);
		}
		
		int b[]=new int[6];
		for(int i=1;i<=b.length-1;i++) {
			b[i]=i;
			System.out.println(b[i]);
		}
		
		for(int i : b) {
			b[i]=i;
			System.out.println(i);
		}
		
		

	}

}
