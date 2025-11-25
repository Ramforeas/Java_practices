package main.prac_2.number_2;

class Ball {
    private double x;
    private double y;

    public Ball(double x, double y) {      this.x = x;
       this.x = x;
       this.y = y;
    }

    public Ball() {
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

    public void setXY(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public void move(double xDisp, double yDisp) {
        this.x += xDisp;
        this.y += yDisp;
    }

    @Override
    public String toString() {
        return String.format("x = %.2f\ny = %.2f", this.x, this.y);
    }
}

public class TestBall {
    public static void main(String[] args) {
        Ball ball = new Ball(3.4343, 45.35993);
        ball.move(10, 10);
        System.out.println(ball);
    }
}
