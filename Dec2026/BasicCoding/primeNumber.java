package Dec2026.BasicCoding;

import java.util.Scanner;

public class primeNumber {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        Boolean isPrime = num >1;

        for(int i=2;i*i<=num;i++){
            if(num %2==0){
                isPrime= false;
                break;

            }
        }
        System.out.print(isPrime ? "prime " : "Not prime");
    }
}
