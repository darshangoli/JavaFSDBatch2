public class NaturalNumbers {
    void forLoop(){
        for(int i=0; i<=100; i=i+2){
            System.out.println(i);
        }
    }

    void whileLoop(){
        int i=0;
        while(i<=100){
            System.out.println(i);
            i+=2;
        }
    }

    void doWhileLoop(){
        int i=0;
        do{
            System.out.println(i);
            i+=2;
        }
        while(i<=100);
    }
    public static void main(String[] args) {
        NaturalNumbers obj = new NaturalNumbers();
        obj.forLoop();
        obj.whileLoop();
        obj.doWhileLoop();
    }
}
