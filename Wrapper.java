class Wrapper
{
    public static void main(String args[])
    {
        // 1️⃣ Integer.parseInt(String, radix)  → binary to decimal
        int x = Integer.parseInt("1000", 2);   // 8
        int y = Integer.parseInt("101", 2);    // 5
        System.out.println("Binary sum = " + (x + y));  // 13



        // 2️⃣ valueOf() → String → Integer object
        Integer f1 = Integer.valueOf("1000"); 
        int f = f1.intValue();                 // object → primitive
        
        Integer f2 = Integer.valueOf("1000");
        int data = f2.intValue();              // object → primitive

        System.out.println("Value sum = " + (data + f));  // 2000



        // 3️⃣ Double example
        Double d1 = Double.valueOf("12.55");
        double d = d1.doubleValue();
        System.out.println("Double value = " + d);



        // 4️⃣ Float example
        Float fl = Float.valueOf("3.14");
        float ff = fl.floatValue();
        System.out.println("Float value = " + ff);



        // 5️⃣ Boolean example
        Boolean b1 = Boolean.valueOf("true");
        boolean b = b1.booleanValue();
        System.out.println("Boolean value = " + b);



        // 6️⃣ Character example
        char c = "A".charAt(0);     // no parse for char
        System.out.println("Character = " + c);

        System.out.println("isDigit(5)? = " + Character.isDigit('5'));
        System.out.println("toUpperCase(a) = " + Character.toUpperCase('a'));



        // 7️⃣ Wrapper Class Constants
        System.out.println("Integer MAX = " + Integer.MAX_VALUE);
        System.out.println("Integer MIN = " + Integer.MIN_VALUE);



        // 8️⃣ Autoboxing & Unboxing
        Integer obj = 50;   // autoboxing
        int num = obj;      // unboxing
        System.out.println("Autobox-Unbox = " + num);
    }
}
