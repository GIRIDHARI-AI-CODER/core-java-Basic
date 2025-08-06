class A 
{
	double test()
	{
		System.out.println("A-test");
		return 1.0;
	}
}
class H extends A
{
	void test ()
	{

		System.out.println("H-test");
		return 30;
	}

	public static void main(String[] args) 
	{
		H obj = new H();
		obj.test();
		System.out.println("done");
	}
}
