public class Methods {
    int add(int num1, int num2){
        int result = num1 + num2;
        return result;
    }
    static int addition(int num1, int num2){
        int result = num1 + num2;
        return result;
    }

    public static void main(String[] args) {
        System.out.println(addition(4, 5));
        System.out.println(addition(9, 10));


        // Methods obj = new Methods();
        // System.out.println("addition : "+obj.add(2, 7));
        // System.out.println("subtraction : "+obj.sub(10, 7));
        // System.out.println("multiplication : "+obj.product(3, 6));
    }
}
