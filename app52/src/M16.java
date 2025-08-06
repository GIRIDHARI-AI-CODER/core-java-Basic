class M16 
{
	public static void main(String[] args) 
	{
		Object o1 = new C();
		A a1 = (A) o1;
		System.out.println("-------------11---------------");
		B b1 = (B) o1;
		System.out.println("-------------22---------------");
			C c1 = (C) o1;
		System.out.println("-------------33---------------");
			D d1 = (D) o1;
		System.out.println("-------------44---------------");
		
	}
}
