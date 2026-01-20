

import java.util.Scanner;
import cal.Calculator;

public class Package_calculation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number 1 : ");
        int n1 = sc.nextInt();

        System.out.print("Enter Number 2 : ");
        int n2 = sc.nextInt();

        Calculator c = new Calculator();

        System.out.println("Sum = " + c.add(n1, n2));
        System.out.println("Sub = " + c.sub(n1, n2));
        System.out.println("Mul = " + c.mul(n1, n2));
        System.out.println("Div = " + c.div(n1, n2));
    }
}
