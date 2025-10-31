import java.util.Scanner;

public class Problem3 {

    public static void printSeries(int n) {
        if (n <= 0) {
            System.out.println("Please enter a number greater than 0");
            return;
        }

        if (n % 2 == 0) {
            n--;
        }

        System.out.print("Output: ");
        for (int i = 0; i < n; i++) {
            System.out.print(2 * i + 1);
            if (i < n - 1) System.out.print(", ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a positive integer (type 'quit' to exit): ");
            String line = sc.nextLine().trim();

            if (line.equalsIgnoreCase("quit")) {
                break;
            }

            try {
                int num = Integer.parseInt(line);

                if (num <= 0) {
                    System.out.println("Invalid input! Enter a number greater than 0.\n");
                    continue;
                }

                System.out.println("Input a = " + num);
                printSeries(num);
                System.out.println();

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer.\n");
            }
        }

        sc.close();
    }
}
