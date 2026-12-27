package Dec2026.BasicCoding;

import java.util.Scanner;

public class TrafficSignal{
    public String trafiicTime(int timer){
        if(timer ==0){
            return "Green";
        }
        else if(timer ==30){
            return "Orange";
        }
        else if(timer >30 && timer <=90){
            return "Red";
        }
        return "Invalid";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Timer: ");
        int timer = sc.nextInt();

        TrafficSignal obj = new TrafficSignal();
        String result = obj.trafiicTime(timer);

        System.out.println(result);
    
;    }
}