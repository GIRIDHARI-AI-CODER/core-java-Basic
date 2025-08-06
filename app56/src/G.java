class  G
{
	int i;
	public static void main(String[] args) 
	{
		final G g1 = new G();
		System.out.println(g1.i);
		g1 = new G();
		System.out.println(g1.i);
		
	}
}
