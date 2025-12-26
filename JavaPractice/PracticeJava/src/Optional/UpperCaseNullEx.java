package Optional;

import java.util.Optional;

public class UpperCaseNullEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//optional - container object, to avoid null pointer exception and checkj null is present or not
		Optional<String> nameContainer= getName();
		if(nameContainer.isPresent()) {
		String name=nameContainer.get();
		name=name.toUpperCase();
		System.out.println(name);
		}else {
			System.out.println("value is not available");
		}
		if(nameContainer.isEmpty()) {
			System.out.println("yes, Empty");
		}
		else {
			System.out.println(nameContainer.get().toUpperCase());
		}

	}
	public static Optional<String> getName(){
//		String name= null;
		String name= "Deepa";

		Optional<String> value = null;
		if(name == null) {
		value = Optional.empty();
		}else {
			value=Optional.of(name);
		}
		return value;
	}

}
