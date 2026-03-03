interface A{
  void showA();
}
interface B{
  void showB();
}





public class Pr13D implements A,B {

  public void showA(){

    System.out.println("A");
  }
  public void showB(){

    System.out.println("B");
  }
  public static void main(String args[])

  {
    Pr13D obj = new Pr13D();
    obj.showA();
    obj.showB();
  }
  
}
