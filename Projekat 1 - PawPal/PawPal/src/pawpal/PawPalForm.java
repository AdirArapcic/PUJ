package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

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
    private JLabel totalLabel;
    private JLabel shelterLabel;
    private JLabel adoptedLabel;
    private JTable dogTable;
    private DogManager manager;

    public PawPalForm() {
        manager = new DogManager();

        loadDataIntoTable();
        updateSummary();

        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String breed = breedField.getText();
                String status = (String) statusCombo.getSelectedItem();
                String size = (String) sizeCombo.getSelectedItem();

                if (name.isEmpty() || breed.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Ime i pasmina ne mogu biti prazni!");
                    return;
                }

                if (age < 0) {
                    JOptionPane.showMessageDialog(null,
                            "Dob ne moze biti negativna!");
                    return;
                }

                Dog d = new Dog(name, age, breed, status, size);

                manager.addDog(d);

                loadDataIntoTable();
                updateSummary();

                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Dob mora biti cijeli broj!");
            }
        });
        clearButton.addActionListener(e -> {
            nameField.setText("");
            ageField.setText("");
            breedField.setText("");
        });
    }

    private void loadDataIntoTable() {
        ArrayList<Dog> list = manager.getAllDogs();

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Status");
        model.addColumn("Velicina");

        for (Dog d : list) {
            model.addRow(new Object[]{
                    d.getName(),
                    d.getAge(),
                    d.getBreed(),
                    d.getStatus(),
                    d.getSize()
            });
        }

        dogTable.setModel(model);
    }
    private void updateSummary() {
        ArrayList<Dog> list = manager.getAllDogs();

        int total = 0;
        int shelter = 0;
        int adopted = 0;

        for (Dog d : list) {
            total++;

            if (d.getStatus().equals("U skloništu")) {
                shelter++;
            }

            if (d.getStatus().equals("Udomljen")) {
                adopted++;
            }
        }

        totalLabel.setText("Ukupno pasa: " + total);
        shelterLabel.setText("U sklonistu: " + shelter);
        adoptedLabel.setText("Udomljeno: " + adopted);
    }
    public JPanel getMainPanel() {
        return mainPanel;
    }
}
