package tasks;

public class primitive_datatype_using_get_set_methods {
	byte b1;
	short s1;
	int i1;
	long l1;
	char ch1;
	public byte getb1() {
		return b1;
	}
	public void setb1(byte b) {
		b1=b;
	}
	public short gets1()
	{
		return s1;
	}
	public void sets1(short s) {
		s1=s;
		
	}
	public int geti1() {
		return i1;
	}
	public void seti1(int i) {
		i1=i;
	}
	public long getl1() {
		return l1;
	}
	public void setl1(long l) {
		l1=l;
	}
	public char getch1() {
		return ch1;
	}
	public void setch1(char Ch)
	{
		Ch=ch1;
	}
	

	public static void main(String[] args) {
		primitive_datatype_using_get_set_methods obj=new primitive_datatype_using_get_set_methods();
		byte b=10;
		obj.setb1(b);
		System.out.println(obj.getb1());
		short S=20;
		obj.sets1(S);
		System.out.println(obj.gets1());
		obj.seti1(30);
		System.out.println(obj.geti1());
		obj.setl1(4000L);
		System.out.println(obj.getl1());
		
	}

}
