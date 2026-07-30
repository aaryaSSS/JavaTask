// Shape.java
// Base class for all shapes. Enforces a common interface (area + price) while
// keeping position fields private — subclasses only inherit color and the two
// abstract methods they must implement.
public abstract class Shape {
    protected String color; // visible to subclasses for price logic
    private double x, y;   // position is stored but not exposed

    public Shape(String color, double x, double y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    // Every concrete shape must supply its own area formula.
    public abstract double calculateArea();

    // Every concrete shape must supply its own pricing rule.
    public abstract double calculatePrice();

    // Returns the shape's color, used by Main when logging results.
    public String getColor() {
        return color;
    }
}

