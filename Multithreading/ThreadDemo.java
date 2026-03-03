class A extends Thread{
    public void run(){
    //    System.out.println("Thread is running..."+Thread.currentThread().getName());
    // 
    for (int i=0;i<5;i++){
      System.out.println("Thread A is running"+ Thread.currentThread().getName()+ " "+i);
    }
  }
}
class B extends Thread{
  public void run(){
    // System.out.println("Thread B is running"+ Thread.currentThread().getName());
  
  for (int i=0;i<5;i++){
      System.out.println("Thread A is running"+ Thread.currentThread().getName()+ " "+i);
    }
  }
}
class C extends Thread{
  public void run(){
    // System.out.println("Thread C is running"+ Thread.currentThread().getName());
  
  for (int i=0;i<5;i++){
      System.out.println("Thread A is running"+ Thread.currentThread().getName()+ " "+i);
    }
  }
}

public class ThreadDemo{
   public static void main(String args[]){
      A ThreadA =new A();
      A ThreadB =new A();
      A ThreadC =new A();
      ThreadA.start();
      ThreadB.start();
      ThreadC.start();
   }
}