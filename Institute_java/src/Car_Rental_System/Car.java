package Car_Rental_System;

public class Car {
	int carId;
	String brand;
	String model;
	double rentalPricePerday;
	
	public int getcarId() {
		return carId;
	}
	public String getbrand() {
		return brand;
	}
	public String getmodel() {
		return model;
	}
	public double getrentalPricePerday() {
		return rentalPricePerday;
	}
	public void setcarId( int id) {
		carId=id;
	}
	public void setbrand(String br) {
		brand=br;
	}
	public void setmodel(String mo) {
		model=mo;
	}
	public void setrentalPricePerday(double rentalprice) {
		rentalPricePerday=rentalprice;
	}

}
