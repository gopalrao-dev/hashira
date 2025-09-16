import java.io.File;
import java.math.BigInteger;
import com.fasterxml.jackson.databind.*;

public class PolynomialSolver {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        // Array of JSON filenames
        String[] files = {"x1.json", "x2.json"};

        for (String filename : files) {
            System.out.println("=== Solving for " + filename + " ===");
            
            JsonNode root = mapper.readTree(new File(filename));

            int n = root.get("keys").get("n").asInt();
            int k = root.get("keys").get("k").asInt();
            int degree = k - 1;

            BigInteger product = BigInteger.ONE;

            for (int i = 1; i <= degree; i++) {
                JsonNode node = root.get(String.valueOf(i));
                int base = Integer.parseInt(node.get("base").asText());
                String value = node.get("value").asText();

                BigInteger r = new BigInteger(value, base);
                product = product.multiply(r);
            }

            if (degree % 2 != 0) {
                product = product.negate();
            }

            System.out.println("Degree: " + degree);
            System.out.println("Constant term c = " + product);
            System.out.println();
        }
    }
}