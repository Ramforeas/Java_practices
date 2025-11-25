package main.prac_12.number_1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Random;

abstract class AbsShape {
    protected Color color;
    protected int x;
    protected int y;

    public AbsShape(Color color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public abstract void draw(Graphics g);
}

class Circle extends AbsShape {
    private int r;

    public Circle(Color color, int x, int y, int r) {
        super(color, x, y);
        this.r = r;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, r*2, r*2);
    }
}

class Rectangle extends AbsShape {
    private int a;
    private int b;

    public Rectangle(Color color, int x, int y, int a, int b) {
        super(color, x, y);
        this.a = a;
        this.b = b;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, a, b);
    }
}

class DrawingShape extends JFrame {
    private AbsShape[] shapes;

    public DrawingShape() {
        setTitle("Random");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        drawShapes();
        setVisible(true);
    }

    public void drawShapes() {
        shapes = Rand(20);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, getWidth(), getHeight());

                for (AbsShape shape : shapes) {
                    shape.draw(g);
                }
            }
        };
        add(panel);
    }


    private AbsShape[] Rand(int cnt) {
        Random random = new Random();
        AbsShape[] shapes = new AbsShape[cnt];

        for (int i = 0; i < cnt; i++) {
            Color color = new Color(random.nextInt(256),
                    random.nextInt(256), random.nextInt(256));

            int x = random.nextInt(getWidth());
            int y = random.nextInt(getHeight());

            if (random.nextBoolean()) {
                int r = 15 + random.nextInt(50);
                shapes[i] = new Circle(color, x, y, r);
            } else {
                int a = 25 + random.nextInt(70);
                int b = 25 + random.nextInt(70);
                shapes[i] = new Rectangle(color, x, y, a, b);
            }
        }

        return shapes;
    }


    public static void main(String[] args) {
        DrawingShape drawingShape = new DrawingShape();
        drawingShape.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                ((DrawingShape)e.getComponent()).drawShapes();
            }
        });
    }
}


