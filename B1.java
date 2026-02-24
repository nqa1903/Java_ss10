public class B1 {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println("Hình tròn:");
        System.out.println("Diện tích = " + circle.getArea());
        System.out.println("Chu vi = " + circle.getPerimeter());

        System.out.println();

        System.out.println("Hình chữ nhật:");
        System.out.println("Diện tích = " + rectangle.getArea());
        System.out.println("Chu vi = " + rectangle.getPerimeter());
    }
}

interface Shape {
    double getArea();
    double getPerimeter();
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }
}