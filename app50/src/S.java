interface A
{

	void test1();
}
interface B
{
	void test2();
}
interface C extends A, B
{
	void test3();
}
interface B extends A
{
	void test1();
}

class S implements C 
{
	public void test1()
	{
		System.out.println("S-test1");
     }  
	public void test2()
	{
		System.out.println("S-test2");
     }  
	public void test3()
	{
		System.out.println("S-test3");
     }  

	public static void main(String[] args) 
	{
		S s1 = new S();
		s1.test1();
		s1.test2();
		s1.test3();
		System.out.println("done");
	}
}
