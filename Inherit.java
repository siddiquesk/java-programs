
class A 
{
	int x,y;
	void f1()
	{
		System.out.println("Hello ");
	}
	A()
	{
		
    System.out.println("parent constructor executed :");
	}
}

class B extends A
{
	int z;
	B()
	{
		
    System.out.println("child constructor executed :");
	}
	void f2()
	{
		System.out.println("class B :");
	}
	
}


class Inherit extends B
{
	Inherit()
	{
		System.out.println("mai class constructor executed:");
	}
public static void main(String args[])
{
	Inherit i1=new Inherit();
	i1.f1();
	i1.f2();
  
}
}