class Example
{
    int x,y;
	void setData(int x, int y) {
    this.x = x;
    this.y = y;  // instance variable y में parameter y का value assign करो
     }
	void display()
	{	
		System.out.println(x);
		System.out.println(y);
	}
	
}
class Thisk
{

public static void main(String args[])
{
Example e1=new Example();
e1.setData(6,8);
e1.display();
}
}