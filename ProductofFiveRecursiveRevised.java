import java.util.Scanner;

public class ProductOfFiveRecursiveRevised {

    private static final int COUNT = 5;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // IMPROVEMENT START: moved input logic into a dedicated method + validation
        double[] numbers = readNumbers(sc, COUNT);
        // IMPROVEMENT END

        // IMPROVEMENT START: recursion now uses "how many numbers left" for clarity
        double product = productRecursive(numbers, COUNT);
        // IMPROVEMENT END

        System.out.println("Product of the five numbers = " + product);

        sc.close();
    }

    // IMPROVEMENT START: new method that handles prompting + input validation
    private static double[] readNumbers(Scanner sc, int howMany) {
        double[] nums = new double[howMany];

        for (int i = 0; i < howMany; i++) {
            nums[i] = readDouble(sc, "Enter number " + (i + 1) + ": ");
        }

        return nums;
    }

    // IMPROVEMENT START: prevents InputMismatchException and re-prompts until valid
    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);

            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            }

            System.out.println("Invalid input. Please enter a numeric value.");
            sc.next(); // discard the bad token
        }
    }
    // IMPROVEMENT END

    // IMPROVEMENT START: clearer recursion signature: product of first n elements
    private static double productRecursive(double[] nums, int n) {
        if (n == 1) {
            return nums[0]; // base case
        }
        return nums[n - 1] * productRecursive(nums, n - 1); // recursive case
    }
    // IMPROVEMENT END
}