package Optional;

import java.util.Optional;

public class OptionalOrElseMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> nameContainer=getName();
		//or()
		//If value is Presented, returns same Optional Object value
		//If value is not presented, then Supplier Functionality will produce another Optional with value
		
	String result=	nameContainer.or(()->{
			return Optional.of("Optional value");
		}).get();
	System.out.println(result);
	
	
	//orElse()- if value presented, return that value
	//If value is not presented, we can configure another value and that will be returned
	String result1=nameContainer.orElse("This is orElse method value");
	System.out.println(result1);
	
	//orElseGet() - If a value is present, returns the value, otherwise returns the result produced by the supplying function
	String result2=nameContainer.orElseGet(()->{
		
		//supplier : returning different values at different times
		return "This orElseGet method";
	});
	System.out.println(result2);
	
	//orElseThrow() - If a value is present, returns the value, otherwise throws NoSuchElementException.
//	String result3=nameContainer.orElseThrow();
//	System.out.println(result3);
	
	//orElseThrow with Supplier-
	try {
		String result3=nameContainer.orElseThrow(()->{
			return new Exception("this is Exception");
		});
		System.out.println(result3);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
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
