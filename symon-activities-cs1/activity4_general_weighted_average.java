public class activity4_general_weighted_average {
public static void main(String[] args){

        int Programming = 95;
        int English =  85;
        int Filipino = 89;
        int Science = 85;
        int Math = 96;
        int PE = 90;
        int Final_Grade = Programming + English + Filipino + Science + Math + PE;
        
        int gwa = Final_Grade / 6; 


        System.out.println("Programming: " + Programming);
        System.out.println("English: " + English);
        System.out.println("Filipino: " + Filipino);
        System.out.println("Science: " + Science);
        System.out.println("Math: " + Math );
        System.out.println("PE: " + PE);
        System.out.println("Final Grade(GWA): " + gwa);


        if(gwa >= 98 && gwa <= 100) {
        System.out.println("With Highest Honors");
        }else if(gwa >= 95){
            System.out.println("With High Honors");
        }else if(gwa >= 90){
            System.out.println("With Honors");
        }else{
            System.out.println("No Honors");
        }

    }
}
