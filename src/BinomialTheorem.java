import java.util.Scanner;

    public class BinomialTheorem {

        // Function to calculate factorial of a number
        public static long factorial(int n) {
            if (n == 0 || n == 1) {
                return 1;
            }
            long result = 1;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
            return result;
        }

        // Function to calculate binomial coefficient C(n, k)
        public static long binomialCoefficient(int n, int k) {
            if (k < 0 || k > n) {
                return 0;
            }
            // Using the property C(n, k) = C(n, n-k) to reduce computations
            if (k > n - k) {
                k = n - k;
            }
            return factorial(n) / (factorial(k) * factorial(n - k));
        }

        // Function to compute and print the binomial expansion
        public static void expandBinomial(int n) {
            System.out.print("(a + b)^" + n + " = ");

            for (int k = 0; k <= n; k++) {
                // Get the binomial coefficient
                long coeff = binomialCoefficient(n, k);

                // Skip terms with coefficient 0 (shouldn't happen for valid k)
                if (coeff == 0) continue;

                // Print the coefficient if it's not 1 or it's the first/last term
                if (coeff != 1 || k == 0 || k == n) {
                    System.out.print(coeff);
                }

                // Print a term
                if (n - k > 0) {
                    System.out.print("a");
                    if (n - k > 1) {
                        System.out.print("^" + (n - k));
                    }
                }

                // Print b term
                if (k > 0) {
                    System.out.print("b");
                    if (k > 1) {
                        System.out.print("^" + k);
                    }
                }

                // Print plus sign if not the last term
                if (k < n) {
                    System.out.print(" + ");
                }
            }
            System.out.println();
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Binomial Theorem Calculator");
            System.out.print("Enter the exponent n: ");
            int n = scanner.nextInt();

            if (n < 0) {
                System.out.println("Exponent must be non-negative.");
            } else {
                expandBinomial(n);
            }

            scanner.close();
        }
    }
