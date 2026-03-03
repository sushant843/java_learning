public class interrupt {
  public static void main(String args[])
  {
    A ThreadA= new A();
    B ThreadB= new B();

    ThreadA.start();
    ThreadB.start();

    ThreadA.interrupt();
  }
}
class A extends Thread{
  
     public void run(){
      try{
       for(int i=0;i<5;i++){
         System.out.println("in thread A "+i);
         Thread.sleep(500);
       }
     }
     catch(InterruptedException e){
      System.out.println("Thread A got interrupted");
     }
    }

}
 class B extends Thread{
     public void run(){
      
       for(int i=0;i<5;i++){
         System.out.println("in thread B "+i);
         try{
           Thread.sleep(500);
         }
         catch(InterruptedException e){
           System.out.println("Thread B got interrupted");
         }
       }

     }

}
