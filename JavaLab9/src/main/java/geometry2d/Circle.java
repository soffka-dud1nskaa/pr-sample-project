package geometry2d;
import java.io.Serial;

public class Circle implements Figure {
    @Serial
    private static final long serialVersionUID = 1L;

    private final double radius;

    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException(
                    "Радиус должен быть больше нуля"
            );
        }
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle: " + radius;
    }
}