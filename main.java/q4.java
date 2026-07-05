import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        if (num1 == num2) {
            System.out.println("NUMBERS ARE EQUAL");
        } else {
            System.out.println("NUMBERS ARE NOT EQUAL");

            if (num1 > num2) {
                System.out.println("FIRST NUMBER BIGGER");
            } else {
                System.out.println("SECOND NUMBER BIGGER");
            }
        }

        input.close();
    }
}
