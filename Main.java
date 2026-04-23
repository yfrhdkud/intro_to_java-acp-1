import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //int num1 = 15;
        //int num2 = 18741;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number 1: ");
        int num1 = scanner.nextInt();

        System.out.println("Enter number 1: ");
        int num2 = scanner.nextInt();

        scanner.close();
        
        int c = num1 + num2;
        System.out.println(c);
    }
}