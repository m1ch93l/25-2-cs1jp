public class activity7_multiplication_table {

    public static void main(String[] args) throws Exception {
        
        int num = 15;
        int counting = 1;

        System.out.println("Multiplication Table of 7: ");

        do {
            System.out.println(num + " x " + counting + " = " + (num * counting));
            counting = counting + 1;
            Thread.sleep(500);
        } while (counting <= 10);

        System.out.println("Multiplication Table Completed");
    }
}
