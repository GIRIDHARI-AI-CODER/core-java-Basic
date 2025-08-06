class K
{
	public static void main(String[] args) 
	{
		System.out.println("main begin");
		int i = 1;
		int j = 5;
		test(i++  +  j++  +   i++  +   j++,  i++  +  j++ +  i++ +  j++);
//		test(1  +  5  +   2  +   6,  3  +  7 +  4 +  8);
//		test(14,  22);
		System.out.println("main end:" + i + ", " + j);	//i = 5, j = 9
	}

	static void test(int i, int j)
	{
		System.out.println("test:" + i + ", " + j);
		i = 10;
		j = 20;
	}
}
