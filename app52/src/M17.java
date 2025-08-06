class M17 
{
	public static void main(String[] args) 
	{
		B b1 = new C();
		A a1 = b1;
		C c1 = (C)b1;
		System.out.println("-------------------1---------------------");
		///D d1 =(D) b1;
		System.out.println("-------------------2---------------------");
	//	D d1 = (D) c1;
		System.out.println("-------------------2---------------------");

	}
}
