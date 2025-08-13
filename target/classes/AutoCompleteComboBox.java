import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class AutoCompleteComboBox {
    private JFrame frame;
    private JComboBox<String> comboBox;
    private DefaultComboBoxModel<String> comboBoxModel;

    public AutoCompleteComboBox() {
        frame = new JFrame("AutoComplete JComboBox Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout());

        // Tạo model cho JComboBox
        comboBoxModel = new DefaultComboBoxModel<>();
        comboBoxModel.addElement("apple");
        comboBoxModel.addElement("banana");
        comboBoxModel.addElement("grape");
        comboBoxModel.addElement("orange");
        comboBoxModel.addElement("pineapple");
        comboBoxModel.addElement("strawberry");

        // Tạo JComboBox với editable
        comboBox = new JComboBox<>(comboBoxModel);
        comboBox.setEditable(true);

        // Thêm KeyListener để tự động điền
        JTextField textField = (JTextField) comboBox.getEditor().getEditorComponent();
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String input = textField.getText();
                updateComboBoxModel(input);
            }
        });

        frame.add(comboBox);
        frame.setVisible(true);
    }

    private void updateComboBoxModel(String input) {
        comboBoxModel.removeAllElements();
        if (input.isEmpty()) {
            // Nếu không có đầu vào, thêm lại tất cả các mục
            comboBoxModel.addElement("apple");
            comboBoxModel.addElement("banana");
            comboBoxModel.addElement("grape");
            comboBoxModel.addElement("orange");
            comboBoxModel.addElement("pineapple");
            comboBoxModel.addElement("strawberry");
        } else {
            // Thêm các mục phù hợp với đầu vào
            String[] data = {"apple", "banana", "grape", "orange", "pineapple", "strawberry"};
            for (String item : data) {
                if (item.toLowerCase().startsWith(input.toLowerCase())) {
                    comboBoxModel.addElement(item);
                }
            }
        }
        comboBox.showPopup(); // Hiển thị popup để người dùng chọn
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AutoCompleteComboBox::new);
    }
}
