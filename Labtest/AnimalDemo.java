interface Animal {
    void speak();
}
class Dog implements Animal {
    public void speak() {
        System.out.println("Dog barks");
    }
}
class Cat implements Animal {
    public void speak() {
        System.out.println("Cat meows");
    }
}
public class AnimalDemo {
    public static void main(String[] args) {
        Animal d = new Dog();
        Animal c = new Cat();
        d.speak();
        c.speak();
    }
}
