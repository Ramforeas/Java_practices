package main.prac_4.number_3;

abstract class Shape {
    protected String color;
    protected boolean filled;

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public Shape() {
        this.color = "";
        this.filled = false;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return this.filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    abstract double getArea();
    abstract double getPerimeter();
}

class Circle extends Shape {
    protected double radius;

    public Circle() {
        super();
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }


    @Override
    double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("Фигура Circle имеет радиус %.3f, площадь %.3f и периметр %.3f", this.radius, this.getArea(), this.getPerimeter());
    }
}

class Rectangle extends Shape {
    protected double width;
    protected double length;

    public Rectangle() {
        this.length = 0.0;
        this.width = 0.0;
    }

    public Rectangle(double length, double width) {
        this.width = width;
        this.length = length;
    }

    public Rectangle(double length, double width, String color, boolean filled) {
        super(color, filled);
        this.length = length;
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    @Override
    double getArea() {
        return width*length;
    }

    @Override
    double getPerimeter() {
        return 2*(width+length);
    }

    @Override
    public String toString() {
        return String.format("Фигура Rectangle имеет стороны с длинами %.3f и %.3f " +
                ", площадь %.3f и периметр %.3f", this.length, this.width, this.getArea(), this.getPerimeter());
    }
}

class Square extends Rectangle {
    public Square() {
        super();
    }
    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public Square(double side) {
        super(side, side);
    }

    public double getSide() {
        return this.length;
    }

    public void setSide(double side) {
        this.length = length;
    }

    @Override
    public String toString() {
        return String.format("Фигура Square имеет стороны с длинами %.3f " +
                ", площадь %.3f и периметр %.3f", this.length, this.getArea(), this.getPerimeter());
    }
}



public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5),
                new Circle(10, "black", true),
                new Rectangle(7,8),
                new Square(5)
        };

        for (Shape shape : shapes) {
            System.out.println(shape);
        }

        System.out.println(shapes[1].getColor());
    }
}
