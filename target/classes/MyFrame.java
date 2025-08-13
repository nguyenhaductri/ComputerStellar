import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MyFrame extends JFrame {
    public MyFrame() {
        // Tạo một JPanel để chứa JLabel
        JPanel panel = new JPanel();
        
        // Tạo JLabel với tên lblPhoto
        JLabel lblPhoto = new JLabel();
        
        // Cài đặt icon cho lblPhoto
        lblPhoto.setIcon(new ImageIcon("path/to/your/icon.png")); // Thay đổi đường dẫn tới icon của bạn
        
        // Thêm lblPhoto vào panel
        panel.add(lblPhoto);
        
        // Thêm panel vào frame
        add(panel);
        
        // Cấu hình frame
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MyFrame();
    }
}

