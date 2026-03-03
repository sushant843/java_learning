public class join {
  public static void main(String args[]) throws InterruptedException {
    A ThreadA = new A();
    B ThreadB = new B();

    ThreadA.start();
    ThreadA.join(); // Main thread waits for ThreadA to finish
    ThreadB.start();
  }
}
class A extends Thread {
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Thread A is running " + Thread.currentThread().getName() + " " + i);
    }
  }
}
class B extends Thread {
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Thread B is running " + Thread.currentThread().getName() + " " + i);
    }
  }
}

