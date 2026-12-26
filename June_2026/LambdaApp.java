package June_2026;

interface AdditionOperation{
    int sum(int a, int b);
}
public class LambdaApp {
    public static void main(String[] args){
        AdditionOperation add = (a,b) -> a + b;
        System.out.println(add.sum(10, 20));
    }
    
}
