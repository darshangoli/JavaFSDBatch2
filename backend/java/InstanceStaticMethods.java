public class InstanceStaticMethods {
    int a;
    int b;
    int add(){
        return a + b;
    }
    public static void main(String[] args) {
        InstanceStaticMethods obj = new InstanceStaticMethods();
        int a = 5;
        int b = 6;
        System.out.println(obj.add());
    }
}
