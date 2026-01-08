package tasks;

public class Car {
	String carMake;
	String carModel;
	int manufacturingYear;
	public void addCarDetails(String make, String model, int year) {
		carMake=make;
		carModel=model;
		manufacturingYear=year;
	}
	public String displayDetails() {
		return "carMake: "+ carMake+ "carModel: "+ carModel +"manufacturingYear: " + manufacturingYear;
	}
	public static void main(String[] args) {
		Car obj=new Car();
		obj.addCarDetails("making", "tayota", 2025);
		String result=obj.displayDetails();
		System.err.println(result);
		
	}

}
