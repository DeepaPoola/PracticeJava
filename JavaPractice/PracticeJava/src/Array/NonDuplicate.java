package Array;

public class NonDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []a= {2,1,4,2,1,6};
		int b[]= new int [6];
		
		for(int i=0;i<a.length;i++){
			boolean isDuplicate=false;
			for(int j=i+1;j<a.length;j++) {
				if ( a[i] != a[j]) {
                  b[j]=a[j];
                }

			}
			

		}
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		

	}

}
