public class setPriority {
  public static void main(String args[]){
    A ThreadA =new A();
    B ThreadB =new B();

    ThreadA.setPriority(Thread.MAX_PRIORITY); // Setting highest priority
    ThreadB.setPriority(Thread.MIN_PRIORITY); // Setting lowest priority

    ThreadA.start();
    ThreadB.start();
  }
}
class A extends Thread{
  public void run(){
    for(int i=0;i<5;i++){
      System.out.println("Thread A is running "+ Thread.currentThread().getName()+ " with priority " + Thread.currentThread().getPriority() + " " + i);
    }
  }
}
class B extends Thread{
  public void run(){
    for(int i=0;i<5;i++){
      System.out.println("Thread B is running "+ Thread.currentThread().getName()+ " with priority " + Thread.currentThread().getPriority() + " " + i);
    }
  }
}
