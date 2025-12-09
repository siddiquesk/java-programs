class Box {
    int width, height;

    Box() {
        this(10, 20);  // दूसरे constructor को call कर रहा हूँ
        System.out.println("Default constructor called");
    }

    Box(int width, int height) {
        this.width = width;
        this.height = height;
        System.out.println("Parameterized constructor called");
    }

    void display() {
        System.out.println("Width = " + width + ", Height = " + height);
    }
}

public class ThisWithFunction {
    public static void main(String[] args) {
        Box b = new Box();
        b.display();
    }
}


