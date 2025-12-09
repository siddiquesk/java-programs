class A {
    private int x;  // private variable
    private int y;  // private variable

    A(int x, int y) {
        this.x = x;  // this.x refers to class variable
        this.y = y;
        System.out.println("Parent constructor executed");
    }

    // Getter methods to access private variables in child class
    int getX() {
        return x;
    }

    int getY() {
        return y;
    }

    void show() {
        System.out.println("Parent class A: x = " + x + ", y = " + y);
    }
}

class B extends A {
    private int x;  // child class ka apna variable

    B(int a, int b, int x) {
        super(a, b);  // Parent class constructor call
        this.x = x;   // child class variable
        System.out.println("Child class B constructor executed");
    }

    void display() {
        System.out.println("Child class B: x = " + this.x);
        System.out.println("Accessing parent class variables using super:");
        System.out.println("x = " + super.getX());
        System.out.println("y = " + super.getY());
    }
}

class SingleInherit extends B {
    SingleInherit(int a, int b, int x) {
        super(a, b, x);  // call B's constructor
        System.out.println("SingleInherit constructor executed");
    }

    void printAll() {
        System.out.println("Inside SingleInherit class:");
        display();     // B's method, jo super and this use karta hai
        super.show();  // parent class A ka method show()
    }

    public static void main(String args[]) {
        SingleInherit obj = new SingleInherit(10, 20, 30);
        obj.printAll();
    }
}
