import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class AutoCompleteExample {
    private JFrame frame;
    private JTextField textField;
    private JList<String> suggestionList;
    private DefaultListModel<String> listModel;
    private JPopupMenu popupMenu;

    public AutoCompleteExample() {
        frame = new JFrame("AutoComplete Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        textField = new JTextField(20);
        listModel = new DefaultListModel<>();
        suggestionList = new JList<>(listModel);
        suggestionList.setVisibleRowCount(5);
        suggestionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        popupMenu = new JPopupMenu();
        popupMenu.add(new JScrollPane(suggestionList));

        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String input = textField.getText();
                listModel.clear();
                if (!input.isEmpty()) {
                    ArrayList<String> suggestions = getSuggestions(input);
                    for (String suggestion : suggestions) {
                        listModel.addElement(suggestion);
                    }
                    if (!suggestions.isEmpty()) {
                        popupMenu.show(textField, 0, textField.getHeight());
                    } else {
                        popupMenu.setVisible(false);
                    }
                } else {
                    popupMenu.setVisible(false);
                }
            }
        });

        suggestionList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String selectedValue = suggestionList.getSelectedValue();
                if (selectedValue != null) {
                    textField.setText(selectedValue);
                    popupMenu.setVisible(false);
                }
            }
        });

        frame.add(textField);
        frame.setVisible(true);
    }

    private ArrayList<String> getSuggestions(String input) {
        ArrayList<String> suggestions = new ArrayList<>();
        // Thay thế danh sách này bằng dữ liệu thực tế của bạn
        String[] data = {"apple", "banana", "grape", "orange", "pineapple", "strawberry"};
        for (String item : data) {
            if (item.toLowerCase().startsWith(input.toLowerCase())) {
                suggestions.add(item);
            }
        }
        return suggestions;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AutoCompleteExample::new);
    }
}
