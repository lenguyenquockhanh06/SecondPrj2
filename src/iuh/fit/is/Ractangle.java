package iuh.fit.is;

/**
 * @description: Bài tập
 * @author:  Lê Nguyễn Quốc Khánh
 * @version: 1.0
 * @created: 29-Aug-2025
 */
public class Ractangle {
    private double length;
    private double width;

    public Ractangle(double length, double width) {
        if (length < 0 || width < 0) {
            throw new IllegalArgumentException("Length and width must be greater than 0");
        }
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double newVal) {
        if (newVal < 0) {
            throw new IllegalArgumentException("Length must be greater than 0");
        }
        this.length = newVal;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double newVal) {
        if (newVal < 0) {
            throw new IllegalArgumentException("Width must be greater than 0");
        }
        this.width = newVal;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    public double getArea() {
        return length * width;
    }

    @Override
    public String toString() {
        return String.format("Rectangle[length=%.2f, width=%.2f, perimeter=%.2f, area=%.2f]",
                length, width, getPerimeter(), getArea());
    }
}
