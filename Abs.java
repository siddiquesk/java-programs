abstract class Demo
{
	private int x,y;
	Demo(int p,int q)
	{
		x=p;
		y=q;
      System.out.println("parent constructor executed");
	}
	abstract void f3();
	void setDisplay()
	{
		System.out.println("x = "+x);
		System.out.println("y = "+y);
	}
	
}

class Abs extends Demo
{
	public void f3()
	{
		
	}
	Abs()
	{
		super(10,20);
      System.out.println("child constructor executed");
	}

public static void main(String args[])
{
 Abs d1=new Abs();
 d1.setDisplay();
}

}

