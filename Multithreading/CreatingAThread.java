 class A extends Thread{
  
     public void run(){
      try{Thread.sleep(1000);
       System.out.println("in thread A");

     }
     catch(InterruptedException e){
      System.out.println("Thread got interrupted");
     }
    }

}
 class B extends Thread{
     public void run(){
      
       System.out.println("in thread B");

     }

}

public class CreatingAThread {
  public static void main(String args[])
  {
    A ThreadA= new A();
    B ThreadB= new B();

    ThreadA.start();
    ThreadB.start();

  }
}
