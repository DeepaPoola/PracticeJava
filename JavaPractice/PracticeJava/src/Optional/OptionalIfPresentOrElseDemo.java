package Optional;

import java.util.Optional;

public class OptionalIfPresentOrElseDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ifPresent() - is a consumer so no need to write it in if block.value present gives value otherwise not return any value 
		Optional<String> nameContainer= getName();
		nameContainer.ifPresent(value->System.out.println(value.toUpperCase()));
		
		//ifPresentOrElse()
		nameContainer.ifPresentOrElse(
				//when value is present
				(val)->{
					System.out.println(val.toUpperCase());
				},
				//if value not present default logic
				()->{
					System.out.println("value not presented");
				}
				);

	}

	public static Optional<String> getName(){
		String name= "deepa";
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
