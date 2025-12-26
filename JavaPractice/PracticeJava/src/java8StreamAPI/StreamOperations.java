package java8StreamAPI;

import java.util.ArrayList;
import java.util.List;

public class StreamOperations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//operations
		//Intermediate - when we call a method belongs to Intermediate operations,
		//it will always returns another stream object of the operation results
		//we can call many intermediate operations on same instance as chain of methods
		//this is called as pipeline on same Stream source
		//Intermediate operations are executed only once when we invoke terminal operation
		
		//Terminal operations- we can call only one terminal method on any stream instance
		//when we call terminal method, immediately we will get the result of all pipelined operations on the Stream object

		//Stream pipeline combination of intermediate operations and terminal operations
		
		
	}
	public static List<Employee> employeeList(){
		
		List<Employee> employeeList = new ArrayList<>();
		
		employeeList.add(new Employee(6,"six","Hyderabad",43,"Male","security",2016,25000.0));
		
		return employeeList;
		
	}

}
