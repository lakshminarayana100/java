package while_loop;

public class Armstrong_number {
/*  153 -> 1^3 + 5^3 + 3^3
 *         1 + 125 + 27
 *          =153*/
	public static void main(String[] args) {
		int n=153;
		int sum=0;
		int temp=n;
		while(n!=0)
		{
			int r=n%10;
			sum=sum+(r*r*r);
			n=n/10;
		}
		if(temp==sum) {
			System.out.println("Armstrong number.");
		}
		else {
			System.out.println("Not a Armstrong number");
		}
	}

}
