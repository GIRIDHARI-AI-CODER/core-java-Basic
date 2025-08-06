class A 
{
	int i;
	static A test(A a1, A  a2)
	{
		A a3 = new A();
		int temp = a1.i;
		a1.i = a2.i;
		a2.i = temp;
		a3.i =  a1.i + a2.i;
		return a3;
	}
	public static void main(String[] args) 
	{
		A ref1 = new A();
		ref1.i = 10;
		A ref2 = new A();
		ref2.i = 20;
		A ref3 = test(ref1, ref2);
		System.out.println(ref1.i);
		System.out.println(ref2.i);
		System.out.println(ref3.i);
	}
}
