
// Rectangle.java
// Represents a rectangle shape. Extends Shape and provides rectangle-specific
// area and pricing calculations.
public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(String color, double x, double y, double width, double height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    // Area = width * height
    @Override
    public double calculateArea() {
        return width * height;
    }

    // Base price is $80 per unit area; blue rectangles carry a 30% surcharge.
    @Override
    public double calculatePrice() {
        double basePrice = 80 * calculateArea();
        return color.equalsIgnoreCase("blue") ? basePrice * 1.3 : basePrice;
    }
}