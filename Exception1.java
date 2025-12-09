
class Exception1
{
public static void main(String args[])
{
	System.out.println(5/0);
	String s1=null;
	try{
		System.out.println(s1.length());
	}catch(NullPointerException n1)
	{
		System.out.println(n1.getMessage());
	}
	finally{
	   System.out.println("C");
       System.out.println("A");
	}
 
}

}