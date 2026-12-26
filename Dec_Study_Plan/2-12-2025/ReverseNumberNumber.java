import java.util.Scanner;

public class ReverseNumberNumber{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num = sc.nextInt();

        long reversed = 0;
        while (num != 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        System.out.println(reversed);
        sc.close();
    }
}
