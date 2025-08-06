class D 
{
	public static void main(String[] args) 
	{
		System.out.println(Integer.toBinaryString(85));
	}
}



/*
	85 / 2		==>		42		+		r1
	42 / 2		==>		21		+		r0
	21 / 2		==>		10		+		r1
	10 / 2		==>		5		+		r0
	5 / 2		==>		2		+		r1
	2 / 2		==>		1		+		r0
	1 / 2		==>		0		+		r1
==========================================
										1010101

										(2 power 0)	* 1  +
										(2 power 1)	* 0  +
										(2 power 2)	* 1  +
										(2 power 3)	* 0  +
										(2 power 4)	* 1  +
										(2 power 5)	* 0  +
										(2 power 6)	* 1  =

										1	+	0	+	4	+	0	+	16	+	0	+	64 =
















*/