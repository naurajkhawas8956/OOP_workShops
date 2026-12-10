package week2;

// Q7: Abstract class with an abstract method.
public class Q7 {

    // Abstract class: its object cannot be created, children must implement area().
    static abstract class Shape {
        abstract double area();
    }

    // Circle implements area() using pi * r * r.
    static class Circle extends Shape {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    // Rectangle implements area() using length * width.
    static class Rectangle extends Shape {
        double length, width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }
    }

    public static void main(String[] args) {
        // Create both shapes and print their areas.
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());
    }
}
