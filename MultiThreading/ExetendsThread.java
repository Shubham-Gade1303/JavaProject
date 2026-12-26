class GreetingThread extends Thread{
    @Override
    public void run(){
        System.out.println("Hello from " + getName());
    }
}


public class ExetendsThread{
    public static void main(String args[]){
        new GreetingThread().start();
    }
}
