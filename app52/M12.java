class M12 
{
	public static void main(String[] args) 
	{
		B b1 = new C();
		//C c1 = b1;
		C c1 = (C) b1;
		System.out.println("Hello World!");
	}
}
