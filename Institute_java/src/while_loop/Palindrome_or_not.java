package while_loop;

public class Palindrome_or_not {

	public static void main(String[] args) {
		int n=121;
		int rev=0;
		int temp=n;
		while(n!=0) {
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		if(temp==rev) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a palindrome ");
		}

	}

}
