package geometry2d;

import exceptions.InvalidFigureParameterException;

public class Circle implements Figure {

    private static final long serialVersionUID = 1L;

    private final double radius;

    public Circle(double radius) throws InvalidFigureParameterException {
        if (!Double.isFinite(radius) || radius <= 0) {
            throw new InvalidFigureParameterException(
                    "radius должен быть положительным конечным числом"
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
        return "Circle: radius = " + radius;
    }
    public double getRadius() {
        return radius;
    }
}