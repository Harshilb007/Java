import java.util.Scanner;
class Demo {
    Demo() {
        this(10);
        System.out.println("Default Constructor");
    }

    Demo(int x) {
        System.out.println("Parameterized Constructor: " + x);
    }
}


public class ConstructorChaining {
    public static void main(String[] args) {
        Demo d1 = new Demo();
    }

}