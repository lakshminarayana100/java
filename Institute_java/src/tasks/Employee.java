package tasks;

public class Employee {
	String employeeName;
	int employeeId;
	double employeeSalary;
	public void  addEmployeeDetails(String name, int id, double salary) {
		employeeName=name;
		employeeId=id;
		employeeSalary=salary;
	}
		public String displayDetails() {
	        return "Employee Name: " + employeeName +
	               "Employee ID: " + employeeId +
	               "Employee Salary: " + employeeSalary;
	}
		 public static void main(String[] args) {
		        Employee obj = new Employee();

		        obj.addEmployeeDetails("Rahul", 101, 50000.0);
		        String result=obj.displayDetails();


		        System.out.println(result);
		    }
		}
	