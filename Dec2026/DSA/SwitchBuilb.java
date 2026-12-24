
    package Dec2026.DSA;
    public class SwitchBuilb{
        public int buildSwitch(int n ){
            return (int) Math.sqrt(n);
        }

        public static void main(String[] args){
            int n = 3;

            SwitchBuilb obj = new SwitchBuilb();
            int result = obj.buildSwitch(n);
            System.out.println(result);


        }
    }