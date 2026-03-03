public class Yield {  
    public static void main(String args[]){
      A ThreadA =new A();
      B ThreadB =new B();
      ThreadA.start();
      ThreadB.start();
    }
}
class A extends Thread{
  public void run(){
    for(int i=0;i<5;i++){
      System.out.println("Thread A is running"+ Thread.currentThread().getName()+ " "+i);
      if(i==3){
        System.out.println("Thread A is yielding control...");
        Thread.yield();
    }
  }
}
}
class B extends Thread{
  public void run(){
    for(int i=0;i<5;i++){
      System.out.println("Thread B is running"+ Thread.currentThread().getName()+ " "+i);
      if(i==3){
        System.out.println("Thread B is yielding control...");
        Thread.yield();
    }
  }
}
}