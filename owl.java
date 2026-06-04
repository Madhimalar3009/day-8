abstract class Anim {
    abstract void sound();

    void sleep() {
        System.out.println("animal is sleeping");
    }
}

class Dog extends Anim {
    void sound() {
        System.out.println("dog barks");
    }
}

class owl {
    public static void main(String[] args) {
        Dog d = new Dog();

        d.sound();
        d.sleep();
    }
}