interface Demo {
    int x = 10;  // by default public static final
    void f2();
}

class Interface1 implements Demo {
    public void f2() {
        System.out.println("Interface executed with x = " + x);
    }
    
    public static void main(String[] args) {
        Interface1 i1 = new Interface1();
        i1.f2();
    }
}
