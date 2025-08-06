interface A
{

	void test1();
}
interface B extends A
{
	void test1();
}

class C implements B 
{
	public void test1()
	{
		System.out.println("C-test1");
     }  
	public void test2()
	{
		System.out.println("C-test2");
     }  

	public static void main(String[] args) 
	{
		C c1 = new C();
		c1.test1();
		c1.test2();
		System.out.println("done");
	}
}
