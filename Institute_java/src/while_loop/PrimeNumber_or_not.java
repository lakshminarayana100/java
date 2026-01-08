package while_loop;

public class PrimeNumber_or_not {

	/*public static void main(String[] args) {
		int n=7;
		int i, j=0;
		for(i=1;i<=n;i++) {
			if(n%i==0) {
				j++;
			}
		}
		if(j==2)
			System.out.println("Prime Number");
		else
			System.out.println("Not a prime number");

	} */
	public boolean isPrime(int num) {
		int count=0;
		for(int i=1;i<=num;i++){
			if(num%i==0) {
				count++;
			}
		}
		return count==2;
	}
	public static void main(String[] args) {
		PrimeNumber_or_not obj=new PrimeNumber_or_not();
		System.out.println(obj.isPrime(5)? "prime":"not Prime");
	}

}
