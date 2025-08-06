class M19 
{
	static void test (Object obj)
	{
		C c1 = (C)  obj;
				System.out.println("done");
	}
	public static void main(String[] args) 
	{
		test (new C());
		System.out.println("-------------------11------------------");
	    test (new D());
		System.out.println("-------------------22------------------");
	    test (new B());
		System.out.println("-------------------33------------------");
	
	}
}
