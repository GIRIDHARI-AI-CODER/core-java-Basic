class M31 
{
	public static void main(String[] args) 
	{
		A a1 = new D();
		System.out.println(a1.i);
		a1.test1();
		if (a1 instanceof B)
		{
			B b1 = (B) a1;
			System.out.println(b1.i);
		b1.test1();
		System.out.println(b1.j);
		b1.test2();
		}
		if (a1 instanceof C)
		{
			C c1 = (C) a1;
			System.out.println(c1.i);
		c1.test1();
		System.out.println(c1.j);
		c1.test2();
		System.out.println(c1.k);
		c1.test3();
		
		}
		if (a1 instanceof D)
		{
			D d1 = (D) a1;
			System.out.println(d1.i);
		d1.test1();
		System.out.println(d1.j);
		d1.test2();
		System.out.println(d1.k);
		d1.test3();
		System.out.println(d1.l);
		d1.test4();
		
		}
	}
}
