class A 
{
	static void test()
		{
		System.out.println("A-test");
		}
	static
	{
		System.out.println("A-SIB");
	}
}
class B extends A
{
	static 
	{
		System.out.println("B-SIB");
	}
}
class M5
{

	public static void main(String[] args) 
	{
		B.tesot();
	}
}
