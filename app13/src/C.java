class C 
{
	public static void main(String[] args) 
	{
		int i = Integer.parseInt("1011010", 2);
		int j = Integer.parseInt("10010110", 2);
		System.out.println(i);
		System.out.println(j);
	}
}


/*
	10010110

		(2 power 0) * 0  +
		(2 power 1) * 1  +
		(2 power 2) * 1  +
		(2 power 3) * 0  +
		(2 power 4) * 1  +
		(2 power 5) * 0  +
		(2 power 6) * 0  +
		(2 power 7) * 1  =

		0  +  2   +  4  +  0   +   16   +    128   =










*/