class A 
{
	void test()
	{
		System.out.println("A-test");
	}
}
class F extends A
{
	void test ()
	{

		System.out.println("F-test");
	}

	public static void main(String[] args) 
	{
		F f1 = new F();
		obj.test();
		System.out.println("done");
	}
}
