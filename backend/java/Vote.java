// eligibility criteria for woman is 16 years and for men it is 18  years
public class Vote {
    void eligible(int age, String gender){
        if(gender.equals("male")){
            if(age < 0){
                System.out.println("age should be more than 0");
            }
            else if(age < 18){
                System.out.println("not eligible to vote");
            }
            else{
                System.out.println("eligible to vote");
            }
        }
        else if(gender.equals("female")){
            if(age < 0){
                System.out.println("age should be more than 0");
            }
            else if(age < 16){
                System.out.println("not eligible to vote");
            }
            else{
                System.out.println("eligible to vote");
            }
        }
        else{
            System.out.println("gender should be male or female");
        }
    }
    public static void main(String[] args) {
        Vote obj = new Vote();
        obj.eligible(17,"fenale");
    }
}
