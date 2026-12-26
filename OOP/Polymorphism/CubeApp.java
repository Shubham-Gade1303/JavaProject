import java.util.*;
class CubeCalculator{
    int no;
    CubeCalculator(int no){
        this.no=no;
    }
    int getCube(){
        return no*no*no;
    }

}
public class CubeApp{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int no = sc.nextInt();

        CubeCalculator c1 = new CubeCalculator(no);
        int result = c1.getCube();
        System.out.println("result: "+ result);
    }
}
