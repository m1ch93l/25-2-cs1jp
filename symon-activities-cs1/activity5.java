public class activity5 {
    public static void main(String[] args) throws Exception {
        
        int counting = 7;
        int num = 1;

        do{
            System.out.println(counting + " x " + num + " = " + (counting * num));
            num = num + 1;
            Thread.sleep(500);
        }while(num <= 10);
        System.out.print("Multiplication Table completed!!");
    }
}
