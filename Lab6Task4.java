import java.util.Scanner;

public class Lab6Task4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char again;

        do {
            System.out.println("\n===== PATTERN MENU =====");
            System.out.println("1. Pattern i");
            System.out.println("2. Pattern ii");
            System.out.println("3. Pattern iii");
            System.out.println("4. Pattern iv");
            System.out.println("5. Pattern v");
            System.out.print("Enter pattern number (1-5): ");
            int choice = input.nextInt();

            switch (choice) {

                // i) Square of stars
                case 1:
                    for (int i = 1; i <= 5; i++) {
                        System.out.println("**********");
                    }
                    break;

                // ii) Left triangle
                case 2:
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                // iii) Inverted left triangle
                case 3:
                    for (int i = 5; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                // iv) Pyramid
                case 4:
                    for (int i = 1; i <= 5; i++) {
                        for (int s = 1; s <= 5 - i; s++) {
                            System.out.print(" ");
                        }
                        for (int j = 1; j <= (2 * i - 1); j++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                // v) Number pattern
                case 5:
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= (i * 2 - 1); j++) {
                            System.out.print(i);
                        }
                        System.out.println();
                    }
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.print("\nDo you want to print another pattern? (y/n): ");
            again = input.next().charAt(0);

        } while (again == 'y' || again == 'Y');

        System.out.println("Program ended.");
        input.close();
    }
}
