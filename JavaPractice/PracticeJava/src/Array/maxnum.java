package Array;

public class maxnum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {2,6,10,3,4,1};
		int max =a[0];
		
		for(int i=0;i<=a.length-1;i++) {
			if(a[i]> max) {
				max =a[i];
			}
		}
		
//		for(int i : a) {
//			if(i> max) {
//				max=i;
//			}
//		}
		System.out.println("max number :"+ max);

	}

}
