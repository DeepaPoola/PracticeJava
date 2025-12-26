package PredefinedFunctionalInterface;

import java.time.LocalDateTime;
import java.util.function.Supplier;

public class SupplierEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Supplier - taking nothing but return result
		
		//get date and time
		Supplier<LocalDateTime> dateTime=()-> LocalDateTime.now();
		
//		System.out.println(dateTime.get());


		printCurrentTimeNow(dateTime);

	}
	
	public static void printCurrentTimeNow(Supplier<LocalDateTime> dateTime) {
		System.out.println(dateTime.get());
	}

}
