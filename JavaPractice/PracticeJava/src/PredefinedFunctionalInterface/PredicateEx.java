package PredefinedFunctionalInterface;

import java.util.function.Predicate;

public class PredicateEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Predicate -condition - and,or,negate,isEqual
		//age>21 years
		Predicate<Integer> agecheck = age -> age>21;
		
		System.out.println(agecheck.test(25));
		if(agecheck.test(32)) {
			System.out.println("eligible");
		}
		
		//employee Object:find out salary>25000
		Employee e1 = new Employee();
		e1.setId(1);
		e1.setSalary(24000);
		e1.setGender("FEMALE");
		
		Predicate<Employee> empSalaryCheck = emp ->emp.getSalary() > 25000;
		
		if(empSalaryCheck.test(e1)) {
			System.out.println("above 25000");
		}
		else {
			System.out.println("below 25000");
		}
		
		Predicate<Employee> femaleCheck = emp -> emp.getGender().equalsIgnoreCase("female");
		
		//and
		boolean result=empSalaryCheck.and(femaleCheck).test(e1);
		System.out.println(result);
		
		//or
		boolean result1=empSalaryCheck.or(femaleCheck).test(e1);
		System.out.println(result1);
		
		//negate
		boolean negatecheck=femaleCheck.negate().test(e1);
		System.out.println(negatecheck);
		
		//isEqual
		Predicate<Employee> baseEmp = Predicate.isEqual(e1);
		Employee e2 = new Employee();
		e2.setId(1);
		e2.setSalary(14000);
		e2.setGender("MALE");

		boolean result2= baseEmp.test(e2);
		System.out.println(result2);
	}

}
