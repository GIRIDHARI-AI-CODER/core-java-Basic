class A 
{
	void test()
	{
		System.out.println("A-test");
	}
}
class E extends A
{
	void test ()
	{

		System.out.println("E-test");
	}

	public static void main(String[] args) 
	{
		E e1 = new E();
		e1.test();
		System.out.println("done");
	}
}
