class P
{
}
class Q extends P
{
}
class R extends Q
{
}
class A
{
	Q test()
	{
		return null;
	}
}
class I extends A
{
     R test()      // co-variant
	{
		 return null;
     }

      public static void main(String[] args) 
	{
		System.out.println("done");
	}
}
