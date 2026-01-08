package Operators;

public class Arithmetic_operators {
	int a=10;
	int b=20;
	public void operators() {
	System.out.println(a+b);
	System.out.println(a-b);
	System.out.println(a*b);
	System.out.println((float)a/b);
	System.out.println(a%b);
	System.out.println("----------------------------------");
	
	float f1=1.5f;
	float f2=2.5f;
	System.out.println(f1+f2);
	System.out.println(f1-f2);
	System.out.println(f1*f2);
	System.out.println(f1/f2);
	System.out.println(f1%f2);
	System.out.println("----------------------------------");
	
	char ch1='a';
	char ch2='b';
	System.out.println(ch1+""+ch2 );
	}
	public static void main(String[] args) {
		Arithmetic_operators obj=new Arithmetic_operators();
		obj.operators();
		
	}

}
