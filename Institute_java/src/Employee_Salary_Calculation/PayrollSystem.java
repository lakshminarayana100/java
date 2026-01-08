package Employee_Salary_Calculation;

public class PayrollSystem {

	public static void main(String[] args) {
		Employee obj=new Employee();
		obj.setemployeeid(400);
	    obj.setemployeeName("ram");
		obj.setsalary(50000D);
		
		System.out.println("Employee Details: ");
		
		System.out.println("Employee Id: "+ obj.getemployeeid());
		System.out.println("Employee Name: "+obj.getemployeeName());
		System.out.println("Employee Slary: "+obj.getsalary());
		
		obj.setsalary(60000D);
		System.out.println("Updated salary: "+ obj.getsalary());

	}

}
