class M23 
{
	static void test (Object obj)
	{
		if (obj instanceof C)
		{
			System.out.println("can convert into C and converting now");
			C c1 = (C) obj;
		}
		else
		{
			System.out,println("sorry....cant be downcasted into C");
		}
	}
	public static void main(String[] args) 
	{
		test(new A());
		System.out.println("------------------------------------------");
		
		test(new B());
		System.out.println("------------------------------------------");
		
		test(new C());
		System.out.println("------------------------------------------");
		
		test(new D());
		System.out.println("------------------------------------------");
	}
}
