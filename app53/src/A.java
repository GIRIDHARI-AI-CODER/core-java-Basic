class A 
{
	void test()
	{
		System.out.println("test()");
	}
	void  test(int i)
	{
		System.out.println("test(int)");
	}
	void  test(double i)
	{
		System.out.println("test(double)");
	}

	public static void main(String[] args) 
	{
		A a1 = new A();
		a1.test();
		System.out.println("---------------");
		a1.test(10);
		System.out.println("---------------");
		a1.test(3.4);
		System.out.println("---------------");
	}
}
