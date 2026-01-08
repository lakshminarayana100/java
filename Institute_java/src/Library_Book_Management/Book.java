package Library_Book_Management;

public class Book {
	int bookId;
	String title;
	String author;
	double price;
	public int getbookid() {
		return bookId;
	}
	public String gettitle() {
		return title;
	}
	public String getauthor() {
		return author;
	}
	public double getprice() {
		return price;
	}
	public void setbookId(int id) {
		bookId=id;
	}

	public void settitle(String T) {
		title=T;
	}
	public void setauthor(String A) {
		author=A;
	}
	public void setprice(double P) {
		price=P;
	}
}
