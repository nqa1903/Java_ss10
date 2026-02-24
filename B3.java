public class B3 {
    public static void main(String[] args) {
        Duck duck = new Duck("Vịt trời");
        Fish fish = new Fish("Cá chép");

        System.out.println(duck.getName());
        duck.swim();
        duck.fly();

        System.out.println();

        System.out.println(fish.getName());
        fish.swim();
    }
}

abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

interface Swimmable {
    void swim();
}

interface Flyable {
    void fly();
}

class Duck extends Animal implements Swimmable, Flyable {
    public Duck(String name) {
        super(name);
    }

    public void swim() {
        System.out.println("Bơi trên mặt nước");
    }

    public void fly() {
        System.out.println("Bay trên bầu trời");
    }
}

class Fish extends Animal implements Swimmable {
    public Fish(String name) {
        super(name);
    }

    public void swim() {
        System.out.println("Bơi dưới nước");
    }
}