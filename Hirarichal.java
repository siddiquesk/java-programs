

class A {
    void parent() { 
        System.out.println("Parent A"); 
    }
}

class B extends A {
    void childB() { 
        System.out.println("Child B"); 
    }
}

class C extends A {
    void childC() { 
        System.out.println("Child C"); 
    }
}

class Hirarichal {
    public static void main(String args[]) {
      C c1=new C();
	  c1.parent();
	  
	  B b1=new B();
	  b1.parent();
    }
}
