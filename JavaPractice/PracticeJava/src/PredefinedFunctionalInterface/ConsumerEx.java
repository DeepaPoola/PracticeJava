package PredefinedFunctionalInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Consumer - accepts single input and returns no result.
		// accept, andThen
		
		List<String> names= List.of("abc","def","Ghi","jKl");
		Consumer<String> upperCase= str -> System.out.println(str.toUpperCase());
		
		upperCase.accept("Hello");
		
		names.forEach(upperCase);
		
		List<String> newList= new ArrayList<String>();
		
		Consumer<String> addToList= str -> newList.add(str);
		
		names.forEach(addToList);
		
		System.out.println(newList);
	}

}
