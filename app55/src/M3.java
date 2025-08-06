class A
{
	static void test()
	{
		System.out.println("A-test");
	}
}
   class B extends A
{
	static void test()
	{
		System.out.println("B-test");
	}
}  
class M3
{
	public static void main(String[] args) 
	{
		A a1 = new A();
		A a2 = new B();
		A[] all = { a1, a2};
		for(A obj: all)
		{
		obj.test();        //  A.test();
		}
	}
}
