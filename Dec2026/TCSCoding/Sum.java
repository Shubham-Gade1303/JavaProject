package Dec2026.TCSCoding;

public class Sum{

    public static void main(String[] args) {
        int[] a ={10,20,30,40,50};
        int sum =0;
        
        for(int i=0;i<a.length;i++){
            sum = sum + a[i]*2;
        }

        System.out.print("Total Sum : "+ sum);
    }
}