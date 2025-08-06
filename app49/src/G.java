abstract class A
{
abstract void test1();
void test2()
{
System.out.println("A-test2");
}
}
abstract void test3();

}
class G extends A
{
void test1()
{
System.out.println("G-test1");
}
void test3()
{
System.out.println("G-test3");
}
public static void main(String[] args)
Gg1 = new G();
g1.test1();
g1.test2();
g1.test3();
System.out.println("done"):
}
}