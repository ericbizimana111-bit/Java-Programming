class Hello extends Thread {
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
class Bye extends Thread {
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
public class Main3 {
    public static void main(String[] args) {
        Hello t1 = new Hello();
        Bye t2 = new Bye();
        t1.start();
        t2.start();
    }
}