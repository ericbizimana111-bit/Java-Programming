class Hello implements  Runnable {
    public void run() {
        for(int i =0 ; i < 10;i++ ){
            System.out.println("Hello");
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
class Bye implements Runnable {
    public void run() {
        for(int i =0 ; i < 10;i++ ){
            System.out.println("Byee");
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
// runnable interface is  a function interface
public class InterruptedException {
    public static void main(String[] args) {
        Thread t1 =new Thread(new Hello());
        Thread t2 =new Thread(new Bye());
        t1.start();
        t2.start();
    }
}