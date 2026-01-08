package while_loop;

public class Neon_number {
	//9*9-> 81 ->8+1->9

	public static void main(String[] args) {
	int num=9;
	int sqr=num*num;
	int sum=0;
	while(sqr!=0) {
		int rem=sqr%10;
		sum=sum+rem;
		sqr=sqr/10;
	}
	if(sum==num) {
		System.out.println("Neon Number.");
	}
	else {
		System.out.println("Not a Neon Number.");
	}

	}

}
