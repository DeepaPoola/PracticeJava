package PredefinedFunctionalInterface;

import java.util.function.Function;

public class FunctionEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//find half value from given value
		//Function:- Takes one argument of any type and returns a value of same/any type
		//Essentially,it represents a function that transforms an input of type into an output of type R;
		//R apply(T t) T- input type value,r-return type value
		
		Function<Integer,Double> halfVal = i -> i/2.0;
		
		Double result=halfVal.apply(10);
		System.out.println(result);
		
		
		Function<String,String> upperCase= String::toUpperCase;
		
		System.out.println(upperCase.apply("hello"));
		
		//check null and to uppercase
		
		Function<String,String> stringCheck= str -> str == null ?"Enter valid string":str;
		
		//andThen
		String value=stringCheck.andThen(upperCase).apply("java programming");
		System.out.println(value);
		
		//compose
		String valuecompose=stringCheck.compose(upperCase).apply("java");
		System.out.println(valuecompose);
		
		//identity
		Function <Integer,Integer> identicalvalue = Function.identity();
		System.out.println(identicalvalue.apply(100));
	}

}
