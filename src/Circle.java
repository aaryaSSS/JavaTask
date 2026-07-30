// Circle.java
// Represents a circle shape. Extends Shape and provides circle-specific
// area and pricing calculations.
public class Circle extends Shape {
    private double radius;

    public Circle(String color, double x, double y, double radius) {
        super(color, x, y);
        this.radius = radius;
    }

    // Area = π * r²
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Base price is $100 per unit area; red circles carry a 50% surcharge.
    @Override
    public double calculatePrice() {
        double basePrice = 100 * calculateArea();
        return color.equalsIgnoreCase("red") ? basePrice * 1.5 : basePrice;
    }
}