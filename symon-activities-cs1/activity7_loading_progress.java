public class activity7_loading_progress {
    
    public static void main(String[] args) throws Exception{

        for(int n = 1; n <= 10; n++){
            System.out.print("#");
            Thread.sleep(500);
        }
    System.out.println("\nLoading completed");
    }
}
