
class Animal {
    String name;

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking boo boo...");
    }
}

public class Main {
    public static void main(String[] args) {

        Dog d = new Dog();

        d.name = "Tommy";

        System.out.println("Dog name: " + d.name);

        d.eat();  // Inherited from Animal class

        d.bark(); // Dog's own method
    }
}
