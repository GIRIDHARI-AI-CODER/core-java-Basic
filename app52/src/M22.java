class M22 
{
	public static void main(String[] args) 
	{
		A a1 = new B();
		if (a1 instanceof B)
		{
               System.out.println("converting into B");
			   B b1 = (B) a1;
		}
		if (a1 instanceof C)
		{
               System.out.println("converting into B");
			   C c1 = (C) a1;
		}
		if (a1 instanceof D)
		{
               System.out.println("converting into B");
			   D d1 = (D) a1;
		}
		System.out.println("done");
	}
}
