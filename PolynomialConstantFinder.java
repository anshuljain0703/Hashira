import org.json.JSONObject;

import java.math.BigInteger;
import java.util.Scanner;

public class PolynomialConstantFinder {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Read entire JSON input from stdin
            StringBuilder jsonInput = new StringBuilder();
            while (scanner.hasNextLine()) {
                jsonInput.append(scanner.nextLine());
            }

            // Parse JSON
            JSONObject json = new JSONObject(jsonInput.toString());

            // Extract keys object
            JSONObject keys = json.getJSONObject("keys");
            int n = keys.getInt("n");
            int k = keys.getInt("k");

            int m = k - 1; // Degree of polynomial

            BigInteger[] roots = new BigInteger[m];

            // Read and convert roots 1 through m
            for (int i = 1; i <= m; i++) {
                JSONObject rootObj = json.getJSONObject(String.valueOf(i));
                String baseStr = rootObj.getString("base");
                String valStr = rootObj.getString("value");

                int base = Integer.parseInt(baseStr);
                BigInteger root = new BigInteger(valStr, base);
                roots[i - 1] = root;

                System.out.println("Root " + i + ": base " + base + ", value " + valStr + ", decimal " + root);
            }

            // Compute constant term c = (-1)^m * product of roots
            BigInteger product = BigInteger.ONE;
            for (BigInteger root : roots) {
                product = product.multiply(root);
            }

            if (m % 2 != 0) {
                product = product.negate();
            }

            System.out.println("Constant term c = " + product);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}