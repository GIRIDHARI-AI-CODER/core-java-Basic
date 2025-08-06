class Parent 
{
	void someWork()
	{
		System.out.println("parent somework");
	}
}
class Child extends Parent
{
	void someWork()
	{
		System.out.println("child somework");
	}
}
class M2
{
	public static void main(String[] args) 
	{
		Parent p1 = new Parent();
		Child c1 = new Child();
		Parent[] objects = {p1, c1};
		for(Parent obj : objects)
		{
			obj.someWork();
		}
	}
}