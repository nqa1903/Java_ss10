public class B2 {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota");
        Vehicle bicycle = new Bicycle("Giant");

        System.out.print(car.getBrand() + " - Cách di chuyển: ");
        car.move();

        System.out.print(bicycle.getBrand() + " - Cách di chuyển: ");
        bicycle.move();
    }
}

abstract class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    abstract void move();
}

class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }

    void move() {
        System.out.println("Di chuyển bằng động cơ");
    }
}

class Bicycle extends Vehicle {
    public Bicycle(String brand) {
        super(brand);
    }

    void move() {
        System.out.println("Di chuyển bằng sức người");
    }
}