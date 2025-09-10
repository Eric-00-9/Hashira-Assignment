import java.util.*;

public class PolynomialRoots {

    // Function to convert a number from any base to decimal (base 10)
    public static int convertToDecimal(String value, int base) {
        return Integer.parseInt(value, base); // Parse value as a number in the given base
    }

    // Function to multiply two polynomials
    public static int[] multiplyPolynomials(int[] poly1, int[] poly2) {
        int[] result = new int[poly1.length + poly2.length - 1];
        Arrays.fill(result, 0);

        for (int i = 0; i < poly1.length; i++) {
            for (int j = 0; j < poly2.length; j++) {
                result[i + j] += poly1[i] * poly2[j];
            }
        }
        return result;
    }

    // Function to compute the polynomial coefficients
    public static int[] computePolynomial(List<Integer> roots) {
        int[] polynomial = {1}; // Start with the polynomial (x - r1)

        for (int root : roots) {
            int[] factor = {-root, 1}; // Polynomial factor (x - root)
            polynomial = multiplyPolynomials(polynomial, factor); // Multiply to expand
        }

        return polynomial;
    }

    public static void main(String[] args) {
        // Sample input data
        Map<String, Object> inputData = new HashMap<>();
        Map<String, Integer> keys = new HashMap<>();
        keys.put("n", 4);
        keys.put("k", 3);
        inputData.put("keys", keys);

        // Roots in different bases
        List<String[]> rootsData = Arrays.asList(
            new String[] {"10", "4"}, // Root 1: base 10, value 4
            new String[] {"2", "111"}, // Root 2: base 2, value 111
            new String[] {"10", "12"}, // Root 3: base 10, value 12
            new String[] {"4", "213"}  // Root 4: base 4, value 213
        );

        List<Integer> roots = new ArrayList<>();
        for (String[] rootData : rootsData) {
            int base = Integer.parseInt(rootData[0]);
            String value = rootData[1];
            roots.add(convertToDecimal(value, base)); // Convert to decimal and add to roots
        }

        // Compute the polynomial coefficients
        int[] coefficients = computePolynomial(roots);

        // Output the result
        System.out.println("Polynomial Coefficients: " + Arrays.toString(coefficients));
    }
}
