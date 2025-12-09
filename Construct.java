class Construct
{
    // Constructor
    Construct()
    {
        System.out.println("Constructor executed");
    }
    Construct(int x)
    {
        System.out.println(x);
    }
   

    public static void main(String args[])
    {
          Construct e1 = new Construct();
          Construct e2 = new Construct();
    }
}
