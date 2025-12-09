

class CommandLine
{
public static void main(String args[])
{
int i,s=0;

for(i=0;i<args.length;i++)
{
	s=s+Integer.parseInt(args[i]);
}
int avg=s/args.length;
System.out.println("Total marks is "+s);
System.out.println("Average marks is "+avg);
}
}