package Array;

public class TwoDArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[][] a= new int[5][4];
		int [][]b= {{1,2,3,4},{5,6,7,8}};
		
		for(int i[] :b) {
			for(int j : i) {
				System.out.print(j);
			}
			System.out.println(" ");
			
		}

	}

}
