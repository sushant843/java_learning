interface A {
    void showA();
}
interface B {
    void showB();
}
class MultipleInheritanceDemo implements A, B {
    public void showA() {
        System.out.println("This is method from Interface A");
    }
    public void showB() {
        System.out.println("This is method from Interface B");
    }
    public static void main(String[] args) {
        MultipleInheritanceDemo obj = new MultipleInheritanceDemo();
        obj.showA();
        obj.showB();
    }
}
