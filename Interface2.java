interface InterfaceDemo {
    static int staticVar = 100; // public static final by default
    
    static void staticMethod() {
        System.out.println("Static method in InterfaceDemo");
    }
    
    void instanceMethod();
}

class SuperClass implements InterfaceDemo {
    // Static variable inherited? (Can access via class name or inherited?)
    
    // Implement instance method
    public void instanceMethod() {
        System.out.println("Instance method in SuperClass");
    }
    
    // Static method with same name hides InterfaceDemo's static method
    public static void staticMethod() {
        System.out.println("Static method in SuperClass");
    }
}

class SubClass extends SuperClass {
    // Static variable inherited
    
    // Static method hiding SuperClass's static method
    public static void staticMethod() {
        System.out.println("Static method in SubClass");
    }
    
    // Override instance method
    public void instanceMethod() {
        System.out.println("Instance method in SubClass");
    }
}

public class Interface2 {
    public static void main(String[] args) {
        
        System.out.println("Access interface static variable:");
        System.out.println(Interface2.staticVar);
        // System.out.println(SuperClass.staticVar); // Error, not inherited by class
        
        System.out.println("\nCall interface static method:");
        InterfaceDemo.staticMethod();
        // SuperClass.staticMethod(); // Calls SuperClass's staticMethod, unrelated
        
        System.out.println("\nStatic method calls on classes:");
        SuperClass.staticMethod();  // SuperClass static method
        SubClass.staticMethod();    // SubClass static method
        
        System.out.println("\nInstance methods:");
        SuperClass superObj = new SuperClass();
        SuperClass subObj = new SubClass();
        
        superObj.instanceMethod(); // SuperClass method
        subObj.instanceMethod();   // SubClass overridden method
        
        System.out.println("\nStatic method call using object reference (not recommended):");
        superObj.staticMethod();   // Calls SuperClass.staticMethod() but resolved at compile time
        subObj.staticMethod();     // Calls SuperClass.staticMethod() because type is SuperClass
    }
}
