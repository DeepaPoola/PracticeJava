package Optional;

import java.util.Optional;

public class OptionalMapvsflatMapMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> nameContainer =Optional.of("Deepa");
		//upper case of value
		String result=nameContainer.map(val-> val.toUpperCase()).get();
		System.out.println(result);
		
		//Nested Optional Object
		Optional<Optional<String>> nameContainer1= Optional.of(Optional.of("Deepa"));
		Optional<String> nestedOptObj=nameContainer1.map(val-> val.get());
		result=nestedOptObj.map(val-> val.toUpperCase()).get();
		System.out.println(result);
		
		//flatMap
		result=nameContainer1.flatMap(val-> val).get().toUpperCase();
		System.out.println(result);
	}

}
