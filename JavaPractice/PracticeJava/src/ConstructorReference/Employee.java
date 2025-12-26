package ConstructorReference;

public class Employee {

	private int id;
	private String name;
	private String gender;
	private double salary;
	
	Employee(){
		System.out.println("Employee Constructor with no data");
	}
	//constructor reference
	Employee(int eid, String ename){
		System.out.println("Employee Constructor with  data");
		this.id=eid;
		this.name=ename;
	}
	
	//static method reference
//	static boolean validateEmpDetails(Employee employee) {
//		if(employee.getId()!=0 && employee.getName()!=null) {
//			return true;
//		}
//		return false;
//	}
	
	//non static/instance method reference
	 boolean validateEmpDetails(Employee employee) {
		if(employee.getId()!=0 && employee.getName()!=null) {
			return true;
		}
		return false;
	}
	 //no method arguments
	 boolean validSalary() {
		 return this.getSalary()>0?true:false;
	 }
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	
}
