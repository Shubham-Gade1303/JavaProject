package Dec2026.BasicCoding;

import java.util.Scanner;

public  class bulbSwitchII{
    public int flipLights(int n , int presses){

        if(presses ==0){
            return 1;
        }
        if(n ==1){
            return 2;
        }
        if(n==2){
            return presses == 1 ? 3:4;
        }

        if(presses ==1){
            return 4;
        }
        if(presses ==2){
            return 7;
        }


        return 8;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N : ");
        int n = sc.nextInt();
        
        System.out.print("Presses: ");
        int presses = sc.nextInt();

        bulbSwitchII obj = new bulbSwitchII();
        int result = obj.flipLights(n, presses);
        System.out.print(result);


    }
}