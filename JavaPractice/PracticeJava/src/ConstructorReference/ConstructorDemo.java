package ConstructorReference;

public class ConstructorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		GetEmployeeInstance employee=Employee::new;
		Employee emp=employee.getEmployee(100, "DP");
		System.out.println(emp.getId());
		System.out.println(emp.getName());
	}

}
