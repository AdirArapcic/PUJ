package pawpal;

import javax.swing.*;

public class PawPalForm {
    private JPanel mainPanel;
    private JLabel titleLabel;
    private JLabel JLabelName;
    private JLabel JLabelAge;
    private JLabel JLabelBreed;
    private JLabel JLabelState;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField breedField;
    private JComboBox<String> statusCombo;
    private JComboBox<String> sizeCombo;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton exportButton;
    private JButton clearButton;
    private JButton adoptButton;
    private JPanel buttonPanel;
    private JLabel totalField;
    private JLabel shelterLabel;
    private JLabel adoptedLabel;
    private JTable dogTable;
    public JPanel getMainPanel() {
        return mainPanel;
    }
}
