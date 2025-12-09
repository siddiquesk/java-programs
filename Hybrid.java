interface A {
    void methodA();
}

class B implements A {
    public void methodA() { System.out.println("From B"); }
}

class C implements A {
    public void methodA() { System.out.println("From C"); }
}

class D extends B {
    void methodD() { System.out.println("From D"); }
}

class Hybrid {
    public static void main(String args[]) {
        D obj = new D();
        obj.methodA(); // from B
        obj.methodD(); // from D
    }
}
