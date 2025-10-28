import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomShapesApp extends JPanel {
    private List<Shape> shapes;
    private Random random;

    public RandomShapesApp() {
        shapes = new ArrayList<>();
        random = new Random();
        generateShapes();
    }

    private void generateShapes() {
        for (int i = 0; i < 20; i++) {
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            int x = random.nextInt(600);
            int y = random.nextInt(400);

            int shapeType = random.nextInt(3);
            Shape shape;

            switch (shapeType) {
                case 0:
                    shape = new Circle(color, x, y, random.nextInt(30) + 10);
                    break;
                case 1:
                    shape = new Rectangle(color, x, y, random.nextInt(50) + 20, random.nextInt(50) + 20);
                    break;
                case 2:
                    shape = new Triangle(color, x, y, random.nextInt(40) + 20);
                    break;
                default:
                    shape = new Circle(color, x, y, random.nextInt(30) + 10);
            }

            shapes.add(shape);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Random Shapes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 800);

        RandomShapesApp shapesPanel = new RandomShapesApp();
        frame.add(shapesPanel);

        frame.setVisible(true);
    }
}
