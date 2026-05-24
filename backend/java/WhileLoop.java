import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = "";
        while(! password.equals("java")){
            password = sc.nextLine();
        }
    }
}
