public class Circle {

    private double radius;

    public Circle(double r) {
        radius = r;
    }

    public double getRadius() {
        return radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public double circumference() {
        return 2 * Math.PI * radius;
    }
}
public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(7);
        System.out.println("Radius: " + c.getRadius());
        System.out.println("Area: " + c.area());
        System.out.println("Circumference: " + c.circumference());
    }
}
public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(7);
        System.out.println("Radius: " + c.getRadius());
        System.out.println("Area: " + c.area());
        System.out.println("Circumference: " + c.circumference());
    }
}

