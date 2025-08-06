interface A
{
	void test1();
}

 class N implements A 
{
   public void test1() 
	{
	   System.out.println("N-test1");
	}
	public static void main(String[] args) 
	{
		N n1 = new N();
		n1.test1();
		System.out.println("Hello World!");
	}
}
