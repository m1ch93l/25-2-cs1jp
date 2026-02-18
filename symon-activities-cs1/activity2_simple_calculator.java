public class activity2_simple_calculator
 {
    public static void main(String[] args) {
        
        int n1 = 10;
        int n2 = 10;

        int add = n1 + n2;
        int subtract = n1 - n2;
        int multiply = n1 * n2;
        double divide = (double) n1 / n2;

        System.out.println("Simple calculator");
        System.out.println("\nn1: " + n1);
        System.out.println("n2: " + n2);
        System.out.println("\nAdd: " + add);
        System.out.println("Subtract: " + subtract);
        System.out.println("multiply: " + multiply);
        System.out.println("divide: " + divide);
    }
}
