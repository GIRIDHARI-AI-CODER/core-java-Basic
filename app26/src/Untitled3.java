 Identify direct read ,direct write, indirect read and indirect write in the following program 
 class A 
 { 
	 static int i ;		//	line1
	 static int j = i ;	//	line2	
	 static int k = A.m;	//line3
	 static int m = n ;		//	line4
	 static int n = 30;		//	line5
 
	 static 
	 { 
		 m = 20 ;	//	line6
		 A.m = 30;	//	line7
		 System.out.println(i);	//	line8 
	 } 
	 public static void main(String[] args) 
	 {
		 System.out.println(A.i);	//	line9
		 System.out.println(i);		//	line10
	 } 
 } 
