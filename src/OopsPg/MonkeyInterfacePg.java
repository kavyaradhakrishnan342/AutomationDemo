package OopsPg;

// Interface
interface BasicAnimal {
    void eat();
    void sleep();
}

// Parent class
class Monkey {

    public void jump() {
        System.out.println("Monkey is jumping");
    }

    public void bite() {
        System.out.println("Monkey is biting");
    }
}

// Child class
class Human extends Monkey implements BasicAnimal {

    public void speak() {
        System.out.println("Human is speaking");
    }

    @Override
    public void eat() {
        System.out.println("Human is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Human is sleeping");
    }
}

// Main class
public class MonkeyInterfacePg {

    public static void main(String[] args) {

        Human ob = new Human();
        ob.jump();
        ob.bite();
        ob.speak();
        ob.eat();
        ob.sleep();
    }
}