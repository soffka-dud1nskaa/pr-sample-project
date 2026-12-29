package geometry2d;

import exceptions.InvalidFigureParameterException;

public class Rectangle implements Figure {

    private static final long serialVersionUID = 1L;

    private final double width;
    private final double height;

    public Rectangle(double width, double height)
            throws InvalidFigureParameterException {

        if (!Double.isFinite(width) || width <= 0) {
            throw new InvalidFigureParameterException(
                    "width должен быть положительным конечным числом"
            );
        }

        if (!Double.isFinite(height) || height <= 0) {
            throw new InvalidFigureParameterException(
                    "height должен быть положительным конечным числом"
            );
        }

        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle: width = " + width
                + ", height = " + height;
    }
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
