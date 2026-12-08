abstract class Animal {

    void eat() {
        System.out.println("Dog is eating");
    }

    abstract void sound();
}

class Dog extends Animal {

    void sound() {
        System.out.println("Dog Barks");
    }
}

class Main {
    public static void main(String[] args) {

        Dog obj = new Dog();

        obj.eat();
        obj.sound();
    }
}