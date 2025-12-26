package Optional;

import java.util.Optional;

public class OptionalFilterMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Optional<String> nameContainer=getName();
		
		Optional<String> verifiedContainer=nameContainer.filter(
				//Predicate
				val->val.equalsIgnoreCase("Deepa")
				
				).or(
						()->Optional.of("sds")
						);
		System.out.println(verifiedContainer.get());

	}
	public static Optional<String> getName(){
		String name= "Deepa";
		Optional<String> value =null;
		//Optional.ofNullable(value) creates an Optional that may contain a non-null value or be empty if the value is null.
		//Optional.empty() always creates an explicitly empty Optional with no value inside.

		if(name == null) {
			value=Optional.empty();
//			 value = Optional.ofNullable(name);

		}
		else {
			value=Optional.of(name);
		}
		return value;
	}

}
