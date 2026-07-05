import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- ABSAD Company Discount Menu ---");
            System.out.println("1. Individual Customer");
            System.out.println("2. Retailer");
            System.out.println("3. Exit");
            System.out.print("Select an option: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.print("Enter number of packets ordered: ");
                int packets = input.nextInt();
                double discount;

                if (packets >= 12) {
                    discount = 30;
                } else {
                    discount = 0;
                }

                System.out.println("Individual customer discount: " + discount + "%");

            } else if (choice == 2) {
                System.out.print("Enter number of packets ordered: ");
                int packets = input.nextInt();
                double discount;

                if (packets < 12) {
                    discount = 15;
                } else if (packets >= 13 && packets <= 48) {
                    discount = 30;
                } else if (packets >= 48 && packets <= 84) {
                    discount = 40;
                } else if (packets > 85) {
                    discount = 50;
                } else {
                    discount = 0; // catches edge case (e.g. exactly 12)
                }

                System.out.println("Retailer discount: " + discount + "%");

            } else if (choice == 3) {
                System.out.println("Exiting program. Goodbye!");
            } else {
                System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }

        } while (choice != 3);

        input.close();
    }
}