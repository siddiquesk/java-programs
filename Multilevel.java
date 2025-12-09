

class A
{
	void m1()
	{
		System.out.println("A");
	}
}
class B extends A
{
	void m2()
	{
		System.out.println("B");
	}
}
class C extends B
{
	void m3()
	{
		System.out.println("C");
	}
}


class Multilevel {
    public static void main(String args[]) {
        C obj = new C();
        obj.m1();
        obj.m2();
        obj.m3();
    }
}
