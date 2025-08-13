import javax.swing.*;
import java.awt.*;

public class NewClass {
    private JFrame frame;
    private JPanel panel;

    public NewClass() {
        // Tạo JFrame
        frame = new JFrame("My Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Tạo JPanel
        panel = new JPanel();
        panel.setLayout(new FlowLayout()); // Thiết lập layout cho JPanel

        // Thêm thành phần vào JPanel
        addComponents();

        // Thêm JPanel vào JFrame
        frame.add(panel);
        frame.setVisible(true);
    }

    private void addComponents() {
        // Thêm JLabel
        JLabel label = new JLabel("Hello, World!");
        panel.add(label);

        // Thêm JButton
        JButton button = new JButton("Click Me!");
        button.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Button Clicked!");
        });
        panel.add(button);

        // Thêm một số nút khác
        for (int i = 1; i <= 5; i++) {
            JButton numButton = new JButton("Button " + i);
            numButton.addActionListener(e -> {
                JOptionPane.showMessageDialog(frame, "You clicked Button " + "i");
            });
            panel.add(numButton);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NewClass::new);
    }
}
