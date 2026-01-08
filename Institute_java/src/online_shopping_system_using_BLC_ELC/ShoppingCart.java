package online_shopping_system_using_BLC_ELC;

public class ShoppingCart {

	public static void main(String[] args) {
		Product obj1=new Product();
		Product obj2=new Product();
		obj1.setproductId(100);
		obj1.setproductName("BOOK");
		obj1.setprice(50000);
		obj1.setquantity(10);
		
		obj2.setproductId(101);
		obj2.setproductName("Pen");
		obj2.setprice(35000);
		obj2.setquantity(20);
		
		obj1.setquantity(8);
		obj2.setquantity(15);
		
		System.out.println("Product Details: ");
		System.out.println("\nProdct Id: "+obj1.getproductId());
		System.out.println("\nProduct Name: "+obj1.getproductName());
		System.out.println("\nProduct Price: "+obj1.getproductprice());
		System.out.println("\nProduct Quantity: "+obj1.getquantity());
		
		System.out.println("Product 2 Details: ");
		System.out.println("\nProdct Id: "+obj2.getproductId());
		System.out.println("\nProduct Name: "+obj2.getproductName());
		System.out.println("\nProduct Price: "+obj2.getproductprice());
		System.out.println("\nProduct Quantity: "+obj2.getquantity());
		
		
	}

}
