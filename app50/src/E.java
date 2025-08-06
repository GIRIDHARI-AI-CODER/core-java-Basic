interface A
{
	int i = 10;          // public, static, final
}

class E
{
	public static void main(String[]args)
	{
		System.out.println(A.i);
	}
}