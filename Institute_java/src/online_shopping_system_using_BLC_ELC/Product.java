package online_shopping_system_using_BLC_ELC;

public class Product {
	int productId;
	String productName;
	double price;
	int quantity;
	
	public int getproductId() {
		return productId;
	}
	public String getproductName() {
		return productName;
	}
	public double getproductprice() {
		return price;
	}
	public int getquantity() {
		return quantity;
	}
	public void setproductId(int id) {
		productId=id;
	}
	public void setproductName(String Name)
	{
		productName=Name;
	}
	public void setprice(double P) {
		price=P;
	}
	public void setquantity(int Q) {
		quantity=Q;
	}
}
