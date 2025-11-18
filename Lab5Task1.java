import java.util.Scanner;

public class Lab5Task1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== LAB TASK 1 MENU =====");
        System.out.println("1. Print numbers from A to B (A ≤ B)");
        System.out.println("2. Print numbers from A to B (ascending or descending)");
        System.out.println("3. Sum of N numbers");
        System.out.println("4. Sum of Cubes (1³ + 2³ + ... + N³)");
        System.out.print("Choose an option (1-4): ");
        int choice = input.nextInt();

        switch (choice) {

            // Task (a)
            case 1:
                System.out.print("Enter A: ");
                int A1 = input.nextInt();
                System.out.print("Enter B: ");
                int B1 = input.nextInt();

                for (int i = A1; i <= B1; i++) {
                    System.out.println(i);
                }
                break;

            // Task (b)
            case 2:
                System.out.print("Enter A: ");
                int A2 = input.nextInt();
                System.out.print("Enter B: ");
                int B2 = input.nextInt();

                if (A2 < B2) {
                    for (int i = A2; i <= B2; i++) {
                        System.out.println(i);
                    }
                } else {
                    for (int i = A2; i >= B2; i--) {
                        System.out.println(i);
                    }
                }
                break;

            // Task (c)
            case 3:
                System.out.print("Enter N (number of values): ");
                int N = input.nextInt();
                int sum = 0;

                System.out.println("Enter " + N + " numbers:");
                for (int i = 0; i < N; i++) {
                    sum += input.nextInt();
                }

                System.out.println("Sum = " + sum);
                break;

            // Task (d)
            case 4:
                System.out.print("Enter N: ");
                int num = input.nextInt();
                int cubeSum = 0;

                for (int i = 1; i <= num; i++) {
                    cubeSum += i * i * i;
                }

                System.out.println("Sum of cubes = " + cubeSum);
                break;

            default:
                System.out.println("Invalid choice.");
        }

        input.close();
    }
}
