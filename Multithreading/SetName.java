public class SetName {
  public static void main(String args[]) {
    A ThreadA = new A();
    B ThreadB = new B();

    ThreadA.setName("Alpha");
    ThreadB.setName("Beta");

    ThreadA.start();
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
