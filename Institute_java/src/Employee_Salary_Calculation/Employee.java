package Employee_Salary_Calculation;

public class Employee {
	int employeeid;
	String employeeName;
	double salary;
	public int getemployeeid()
	{
		return employeeid;
	}
	public String getemployeeName() {
		return employeeName;
	}
	public double getsalary() {
		return salary;
	}
	public void setemployeeid(int id) {
		employeeid=id;
	}
	public void setemployeeName(String name) {
		employeeName=name;
	}
	public void setsalary(double S) {
		salary=S;
	}
}
