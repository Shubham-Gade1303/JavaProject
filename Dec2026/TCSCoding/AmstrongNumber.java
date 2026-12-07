package Dec2026.TCSCoding;

import java.util.Scanner;

public class AmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num = sc.nextInt();
        int org = num;

        int count =0;
        int temp =num;
        int sum =0;

        while (temp >0) {
            count++;
            temp = temp /10;
        }
        temp =num;

        while (temp>0) {

            int digit = temp % 10;
            sum = sum + (int) Math.pow(digit, count);
            temp = temp /10;

        }

        if(sum == org){
            System.out.println("Armstrong Number.");
        }else{
            System.out.println("Not Amstrong number");
        }
    }
    
}
