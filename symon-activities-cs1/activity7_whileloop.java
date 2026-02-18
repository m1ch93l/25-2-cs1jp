public class activity7_whileloop {
    public static void main(String[] args)throws Exception{

        int counting = 10;

        while ( counting >= 0){
            System.out.println(counting + " Second Remainig...");
            counting = counting - 1;
            Thread.sleep(500);
        }
         System.out.println("Lift-off");   

    }
}
