import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the last digit of your registration number: ");
        int digit = input.nextInt();

        switch (digit) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 8:
                System.out.println("You are allocated to Lab 4.");
                break;
            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
                System.out.println("You are allocated to Lab 3.");
                break;
            default:
                System.out.println("Invalid digit. Please enter a number from 0 to 9.");
        }

        input.close();
    }
}
