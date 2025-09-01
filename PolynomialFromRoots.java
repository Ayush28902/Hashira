import java.math.BigInteger;
import java.util.*;


public class PolynomialFromRoots {

    /**
     * Converts a number from a given base string representation to a BigInteger.
     * This is useful for handling large numbers that are not in base 10.
     *
     * @param value The string representation of the number.
     * @param base The base of the number (e.g., 2 for binary, 16 for hexadecimal).
     * @return The number as a BigInteger in base 10.
     * @throws NumberFormatException if the value string is not a valid number in the given base.
     */
    public static BigInteger convertRoot(String value, int base) {
        return new BigInteger(value, base);
    }

    /**
     * Multiplies two polynomials represented as arrays of their coefficients.
     * The coefficient at index `i` corresponds to the power of `x^i`.
     *
     * @param poly1 The first polynomial's coefficient array.
     * @param poly2 The second polynomial's coefficient array.
     * @return A new array containing the coefficients of the resulting polynomial.
     */
    public static BigInteger[] multiplyPolynomials(BigInteger[] poly1, BigInteger[] poly2) {
        BigInteger[] result = new BigInteger[poly1.length + poly2.length - 1];
        Arrays.fill(result, BigInteger.ZERO);

        for (int i = 0; i < poly1.length; i++) {
            for (int j = 0; j < poly2.length; j++) {
                result[i + j] = result[i + j].add(poly1[i].multiply(poly2[j]));
            }
        }
        return result;
    }

    /**
    
     *
     * @param roots An array of BigInteger objects representing the roots of the polynomial.
     * @return An array of BigInteger coefficients for the resulting polynomial.
     */
    public static BigInteger[] buildPolynomialFromRoots(BigInteger[] roots) {
        // Start with the polynomial P(x) = 1, represented as a coefficient array [1].
        BigInteger[] poly = new BigInteger[] {BigInteger.ONE};

        // For each root, multiply the current polynomial by the factor (x - root).
        for (BigInteger root : roots) {
            // The factor (x - root) is represented by the coefficients [-root, 1].
            BigInteger[] factor = new BigInteger[] {root.negate(), BigInteger.ONE};
            poly = multiplyPolynomials(poly, factor);
        }
        return poly;
    }

    /**

     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        String[][] rootsData;

        // Use a Scanner to get user input from the console.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the number of roots: ");
            int numRoots = scanner.nextInt();
            scanner.nextLine(); // Consume the newline

            rootsData = new String[numRoots][2];
            for (int i = 0; i < numRoots; i++) {
                System.out.println("\nEnter root " + (i + 1) + ":");
                System.out.print("Enter the base: ");
                rootsData[i][0] = scanner.nextLine();
                System.out.print("Enter the number: ");
                rootsData[i][1] = scanner.nextLine();
            }
        }

        
        BigInteger[] roots = new BigInteger[rootsData.length];
        try {
            for (int i = 0; i < rootsData.length; i++) {
                int base = Integer.parseInt(rootsData[i][0]);
                String value = rootsData[i][1];
                roots[i] = convertRoot(value, base);
            }
        } catch (NumberFormatException e) {
            System.err.println("Error: One of the input values is not a valid number for its base.");
            System.err.println("Details: " + e.getMessage());
            return; 
        }

       
        BigInteger[] coefficients = buildPolynomialFromRoots(roots);

       
        System.out.println("\nPolynomial coefficients (constant term first):");
        for (int i = 0; i < coefficients.length; i++) {
            System.out.println("x^" + i + " coefficient: " + coefficients[i]);
        }
    }
}
