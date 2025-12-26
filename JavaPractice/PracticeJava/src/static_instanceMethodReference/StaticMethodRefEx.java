package static_instanceMethodReference;

public class StaticMethodRefEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//non-static/instance reference
		//create instance for the class where the method is located
		Employee e = new Employee();
		EmployeeValidation validEmployee= e::validateEmpDetails;
		//access instance methods with class name with below condition
				//the method which we are referring from any class name, that method should not contains any 
				//methodarguments and the same method should contains same return value of abstract method which defined inside functional Interface
		EmployeeValidation salaryValidation= Employee::validSalary;


		
		//static method refernece - className::methodname
//		EmployeeValidation validEmployee= Employee::validateEmpDetails;
		
		//validationg employee Details
		Employee emp1=new Employee();
		emp1.setSalary(100000);
		
		System.out.println(validEmployee.isValidEmployee(emp1));
		System.out.println(salaryValidation.isValidEmployee(emp1));
		
		Employee emp2 = new Employee();
		emp2.setId(1);
		emp2.setName("deepa");
		System.out.println(validEmployee.isValidEmployee(emp2));
	}

}
