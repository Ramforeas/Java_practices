package main.prac_2.number_3;

class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Point() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}


class Circle {
    private Point point;
    private double radius;

    public Circle(Point point, double radius) {
        this.point = point;
        this.radius = radius;
    }

    public Circle() {
        this.point = new Point(0,0);
        this.radius = 0.0;
    }

    public Point getPoint() {
        return point;
    }

    public void setPoint(Point point) {
        this.point = point;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    public double getCircumference() {
        return Math.PI * 2 * radius;
    }

    @Override
    public String toString() {
        return String.format("Point: x = %.2f, y = %.2f\nRadius = %.2f",
                this.point.getX(), this.point.getY(), this.radius);
    }
}

public class Tester {
    private Circle[] circles;
    private int count;

    public Tester(int capacity) {
        this.circles = new Circle[capacity];
        this.count = 0;
    }

    public Circle[] getAllCircles() {
        return this.circles;
    }

    public void addCircle(Circle circle) {
        if (count < circles.length) {
            circles[count] = circle;
            count++;
        } else {
            System.out.println("Массив переполнен! Невозможно добавить новую окружность.");
        }
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) {
        Tester tester = new Tester(3);
        tester.addCircle(new Circle(new Point(5,6), 8));
        tester.addCircle(new Circle(new Point(53.35, 858.45), 6.7));
        System.out.println(tester.getAllCircles()[1]);
        System.out.println(tester.count);
    }
}
