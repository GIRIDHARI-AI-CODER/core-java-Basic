class A 
{
	void test()
	{
		System.out.println("A-test()");
	}
}

class B extends A
{
	void test()
	{
		System.out.println("B-test");
	}
}
	class M1
	{
	public static void main(String[] args) 
	{
		A[] elements = new A[2];
		A a1 = new A();
		A a2 = new B();
		elements[0] = a1;
		elements[1] = a2;

	  for (A element : elements )
	  {
		  element.test();
	  }
	}
}
