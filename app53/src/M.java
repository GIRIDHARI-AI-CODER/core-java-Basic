class A
{
	 void test()
	{
          System.out.println("A-test");
	}
}
class M extends A
{
        void test()
	{
			System.out.println("M-test-begin");
			System.out.println("M-test-end");
	}
	public static void main(String[] args) 
	{
		M m1 = new M();
		m1.test();
		
	}
}






