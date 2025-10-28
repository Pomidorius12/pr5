import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimationApp extends JPanel implements ActionListener {
    private int x = 0;
    private int y = 100;
    private final int speed = 5;
    private final int width = 50;
    private final int height = 50;

    public AnimationApp() {
        Timer timer = new Timer(50, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLUE);
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.BLACK);
        g.fillRect(x, y, width, height);

        g.setColor(Color.GREEN);
        g.fillOval(x + 5, y + 5, 15, 15); // "Глаз"
        g.setColor(Color.GREEN);
        g.fillArc(x + 30, y + 10, 15, 15, 0, 180); // "Улыбка"
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        x += speed;
        if (x > getWidth()) {
            x = -width;
        }
        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Анимация");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 300);

        AnimationApp animation = new AnimationApp();
        frame.add(animation);

        frame.setVisible(true);
    }
}