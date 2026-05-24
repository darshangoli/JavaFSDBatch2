public class MaxMin {
    int max(int a, int b){
        if(a > b){
            return a;
        }
        return b;
    }

    int min(int a, int b){
        if(a < b){
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        MaxMin obj = new MaxMin();
        System.out.println(obj.max(2, 4));
        System.out.println(obj.min(2, 4));
    }
}
