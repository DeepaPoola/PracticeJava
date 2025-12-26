package static_instanceMethodReference;

@FunctionalInterface
public interface EmployeeValidation {

	//taking in emp details and checking if , name : true or false
	boolean isValidEmployee(Employee employee);
}
