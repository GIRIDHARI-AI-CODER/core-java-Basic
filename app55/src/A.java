class A {
	int i;
	A(){
	i = 1;
	}
	A(int param) {
	i = param;
	}
	void test(){
	System.out.print("a" + i);
	}
}
	class B extends A{
	int param;
	B(){
	i += i + param;
	}
	B(int param) {
	this();
	i += i + param;
	}
	void test (){
	System. out. print("b" + i);
	System. out . print (param) ;
	}
	public static void main(String[] args)  { 
	A a1 = new A();
	A a2 = new A(10);
	B b1 = new B();
	B b2 = new B(20);
	A[] all = {a1, a2, b1, b2};
	for (A obj : all ){
	obj.test();
	}
}
	}
	