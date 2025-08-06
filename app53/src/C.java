abstract class C
{
	void test()
	{
        System.out.println("test()");
	}
	abstract  void test (int i);
	final void test(int i, int j)
	{
		System.out.println("test(int,int)");
	}
	public static void main(String[] args) 
	{
		System.out.println("Hello World!");
	}
}
