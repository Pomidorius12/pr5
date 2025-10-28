import javax.swing.*;
import java.awt.*;

public class Display extends JPanel {
    private Image image;

    public Display(String imagePath) {
        ImageIcon imageIcon = new ImageIcon(imagePath);
        image = imageIcon.getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
    }

    public static void main(String[] args) {

        String imagePath = args[0];
        JFrame frame = new JFrame("Image Display - " + imagePath);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        Display imagePanel = new Display(imagePath);
        frame.add(imagePanel);

        frame.setVisible(true);
    }
}