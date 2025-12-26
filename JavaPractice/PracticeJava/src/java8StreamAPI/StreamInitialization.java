package java8StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamInitialization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Stream aPi-  wrapper on data source
		//It is not a data structure, it will take data structure as an input to perform operations
		//Stream will not disturb actual data source object
		//Operations of stream will not impact the data source
		
		//stream Initialization
		//1. from collection object
		List<String> values= List.of("one","two","three");
		Stream stream1=values.stream();
		
		//2.Arrays of values
		String[] names= {"one","two","three"};
		Stream<String> stream2=Arrays.stream(names);
		
		//3. Stream methods
		Stream<String> stream3=Stream.of("one","two","three");
		
		//4.generate()
		Stream<String> stream4=Stream.generate(()->"one");
		
		//5.builder()
	   Stream.Builder<String> streamBuilder=Stream.builder();
	   Stream<String> stream5= streamBuilder.add("one").add("two").add("three").build();
	   
	   //6. Empty stream
	   Stream<String> stream6=Stream.empty();

	}

}
