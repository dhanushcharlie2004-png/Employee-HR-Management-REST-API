package Model;

public class Employee {
	private int id;
	private String name;
	private String department;
	private String desgination;
	private double salary;
	
	
		public Employee(int id, String name, String department, String desgination, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.desgination = desgination;
		this.salary = salary;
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
	public String getRole() {
		return desgination;
	}
	public void setRole(String role) {
		this.desgination = role;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}

}
