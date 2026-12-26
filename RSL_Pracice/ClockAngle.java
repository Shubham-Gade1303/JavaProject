package RSL_Pracice;
import java.util.*;
public class ClockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour: ");
        int h = sc.nextInt();

        System.out.print("Enter Minutes: ");
        int min = sc.nextInt();

        double hourAngle = (h % 12) * 30 + min * 0.5;
        double minuteAngle = min * 6;
        double angle = Math.abs(hourAngle - minuteAngle);
        System.out.println(Math.min(angle, 360 - angle));
    }
}
