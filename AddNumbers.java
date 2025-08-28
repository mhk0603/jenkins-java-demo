public class AddNumbers {
    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);

        int sum = num1 + num2;
        int diff = num1 - num2;
        int product = num1 * num2;

        // Handle divide-by-zero safely
        double quotient = (num2 != 0) ? (double) num1 / num2 : Double.NaN;

        System.out.println("Numbers are: " + num1 + " and " + num2);
        System.out.println("Sum is: " + sum);
        System.out.println("Difference is: " + diff);
        System.out.println("Product is: " + product);
        if (num2 != 0) {
            System.out.println("Quotient is: " + quotient);
        } else {
            System.out.println("Division not possible (divide by zero).");
        }
    }
}
