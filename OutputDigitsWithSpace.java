import java.util.Scanner;
import java.lang.String;
public class OutputDigitsWithSpace {
    public static void main(String[] args) {
        int n;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A 5 Digit Number : ");
        n = sc.nextInt();
        String str = Integer.toString(n);
        for(int i = 0; i<str.length(); i++){
            System.out.print(str.charAt(i)+"\t");
        }

    }
}
