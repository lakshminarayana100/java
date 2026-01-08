package Car_Rental_System;

public class CarRentalService {

	public static void main(String[] args) {
		Car obj1 =new Car();
		Car obj2 = new Car();
		
		obj1.setcarId(100);
		obj1.setbrand("Toyota");
		obj1.setmodel("Innova");
		obj1.setrentalPricePerday(10000);
		
		obj2.setcarId(200);
		obj2.setbrand("Ford");
		obj2.setmodel("EcoSport");
		obj2.setrentalPricePerday(8000);
		
		System.out.println("Car 1 Details: ");
		System.out.println("Car Id: "+obj1.getcarId());
		System.out.println("Car Brand: "+ obj1.getbrand());
		System.out.println("Car Model: "+ obj1.getmodel());
		System.out.println("Car Renral Price Per Day: "+ obj1.getrentalPricePerday());
		
		System.out.println("Car 2 Details: ");
		System.out.println("Car Id: "+obj2.getcarId());
		System.out.println("Car Brand: "+ obj2.getbrand());
		System.out.println("Car Model: "+ obj2.getmodel());
		System.out.println("Car Renral Price Per Day: "+ obj2.getrentalPricePerday());

	}

}
