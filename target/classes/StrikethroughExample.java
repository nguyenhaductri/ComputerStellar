import javax.swing.*;
import java.awt.*;

public class StrikethroughExample {
    public static void main(String[] args) {
        // Tạo khung chính
        JFrame frame = new JFrame("Strikethrough Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        
        // Tạo một JLabel để hiển thị văn bản
        JLabel label = new JLabel("Đoạn văn bản bị gạch ngang");
        label.setFont(new Font("Serif", Font.PLAIN, 20));
        
        // Tạo một JPanel để chứa JLabel
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Lấy kích thước của văn bản
                FontMetrics fm = g.getFontMetrics(label.getFont());
                int textWidth = fm.stringWidth(label.getText());
                int textHeight = fm.getHeight();
                
                // Tính toán vị trí vẽ đường gạch ngang
                int x = (getWidth() - textWidth) / 2; // Giữa panel
                int y = getHeight() / 2; // Giữa panel
                
                // Vẽ đường gạch ngang
                g.drawLine(x, y, x + textWidth, y); // Vẽ đường gạch ngang qua văn bản
            }
        };
        
        panel.setLayout(new BorderLayout());
        panel.add(label, BorderLayout.CENTER);
        
        frame.add(panel);
        frame.setVisible(true);
    }
}
