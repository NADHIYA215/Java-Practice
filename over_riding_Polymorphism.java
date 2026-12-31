package poly;

class Animals {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dogs extends Animals {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animals {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class over_riding_Polymorphism {

    public static void main(String[] args) {

        Dogs d = new Dogs();
        d.sound();

        Cat c = new Cat();
        c.sound();
    }
}