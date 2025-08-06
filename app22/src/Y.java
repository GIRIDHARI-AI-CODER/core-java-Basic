class Y
{
	enum Day 
	{
		MON, TUES, WED, THR, FRI, SAT, SUN
	}
	public static void main(String[] args) 
	{

		Day d1 = Day.WED;
		switch(d1)
		{
			case MON:
				System.out.println("case MON");
			case THR:
				System.out.println("case THR");
			case WED:
				System.out.println("case WED");
		}
	}
}