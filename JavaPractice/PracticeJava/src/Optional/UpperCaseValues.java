package Optional;

import java.util.Optional;

public class UpperCaseValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//isPresent - 
	Optional<String> nameContainer= getName();
		if(nameContainer.isPresent()) {
		String name=nameContainer.get();
		name=name.toUpperCase();
		System.out.println(name);
		}
	}
	public static Optional<String> getName() {
		String name="Deepa";
		Optional<String> value= Optional.of(name);
		return value;
	}

}
