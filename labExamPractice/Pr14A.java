
class A extends Thread {
    public void run() {
        System.out.println("Thread A is running");
    }
}
class B extends Thread {
  public void run (){
  System.out.println("thread B is running");
}
}


class Pr14A {
    public static void main(String[] args) {
        new A().start();
        new B().start();
    }
}