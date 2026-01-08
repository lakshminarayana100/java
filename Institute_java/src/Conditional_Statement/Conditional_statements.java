package Conditional_Statement;

public class Conditional_statements {
	public static void bignumber(int a, int b) {
		if(a>b) { 
			System.out.println("A is Big");
		}
		else if (b>a) {
			System.out.println("B is Big");
		}
		else if(a==b) {
			System.out.println("A and B are equal");
		}
		else {
			System.out.println("Invalid");
		}
	}

	public static void main(String[] args) {
		bignumber(20,20);

	}

}
