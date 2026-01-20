import java.util.Scanner;
public class SqCubeInTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("Number\t"+"Square\t"+"Cube");
        for(int i=1; i<=10; i++){
            System.out.println(i + "\t\t"+(int)Math.pow(i, 2) +"\t\t"+(int)Math.pow(i, 3));
        }
    }
}
