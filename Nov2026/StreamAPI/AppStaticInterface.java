package Nov2026.StreamAPI;

interface StaticAddition{

    static int add(int a, int b){
        return a+b;
    }
}
public class AppStaticInterface {
    public static void main(String[] args) {
        System.out.println(StaticAddition.add(10, 10));
    }
}
