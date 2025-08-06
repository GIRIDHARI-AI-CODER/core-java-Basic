class B
{
	void test()
	{
		System.out.println("test()");
	}
	void  test(int i)
	{
		System.out.println("test(int)");
	}
	public int  test(double i)
	{
		System.out.println("test(double)");
		return 20;
	}
	static  String  test(int  i, int  j)
	{
		System.out.println("test(int,int)");
		return "abc";
	}

	public static void main(String[] args) 
	{
		B b1 = new B();
		b1.test();
		System.out.println("---------------");
		b1.test(10);
		System.out.println("---------------");
		b1.test(3.4);
		System.out.println("---------------");
		B.test(10,20);
	}
}
