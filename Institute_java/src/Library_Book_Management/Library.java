package Library_Book_Management;

public class Library {

	public static void main(String[] args) {
		Book obj1= new Book();
		Book obj2= new Book();
		
		obj1.setbookId(100);
		obj1.settitle("Animal");
		obj1.setauthor("Vanga");
		obj1.setprice(500);
		
		obj2.setbookId(101);
		obj2.settitle("RRR");
		obj2.setauthor("Rajamouli");
		obj2.setprice(1000);
		
		System.out.println("book 1 Details: \n");
		System.out.println("The book Id: "+obj1.getbookid());
		System.out.println("Book Title: "+obj1.gettitle());
		System.out.println("Author: "+ obj1.getauthor());
		System.out.println("Price: "+ obj1.getprice());
		
		System.out.println("\nbook 2 Details: \n");
		System.out.println("The book Id: "+obj2.getbookid());
		System.out.println("Book Title: "+obj2.gettitle());
		System.out.println("Author: "+ obj2.getauthor());
		System.out.println("Price: "+ obj2.getprice());

	}

}
