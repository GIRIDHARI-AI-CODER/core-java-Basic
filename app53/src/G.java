class A 
{
	void test()
	{
		System.out.println("A-test");
		return 10;
	}
}
class G extends A
{
	void test ()
	{

		System.out.println("G-test");
		return 30;
	}

	public static void main(String[] args) 
	{
		G g1 = new G();
		obj.test();
		System.out.println("done");
	}
}
