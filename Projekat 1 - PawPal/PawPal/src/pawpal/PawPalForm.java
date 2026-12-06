package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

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
    private JButton loadButton;
    private DogManager manager;
    private ArrayList<Dog> list;
    private int loadedRow = -1;
    private int adoptRow = -1;
    private int deleteRow = -1;
    private int updateRow = -1;

    public PawPalForm() {
        manager = new DogManager();

        loadDataIntoTable();
        updateSummary();

        addButton.addActionListener(e -> {
            deleteRow = -1;
            updateRow = -1;
            adoptRow = -1;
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
            deleteRow = -1;
            updateRow = -1;
            adoptRow = -1;
            nameField.setText("");
            ageField.setText("");
            breedField.setText("");
            loadedRow = -1;
        });
        loadButton.addActionListener(e -> {
            deleteRow = -1;
            updateRow = -1;
            adoptRow = -1;

            int row = dogTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa!");
                return;
            }

            Dog d = list.get(row);

            nameField.setText(d.getName());
            ageField.setText("" + d.getAge());
            breedField.setText(d.getBreed());
            statusCombo.setSelectedItem(d.getStatus());
            sizeCombo.setSelectedItem(d.getSize());

            loadedRow = row;
        });

        updateButton.addActionListener(e -> {
            deleteRow = -1;
            adoptRow = -1;
            int row = dogTable.getSelectedRow();

            if (row == -1 || row != loadedRow) {
                updateRow = -1;
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite i ucitajte psa!");
                return;
            }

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

                Dog d = list.get(row);

                if (updateRow != row) {
                    updateRow = row;
                    JOptionPane.showMessageDialog(null,
                            "Ponovo kliknite Azuriraj za potvrdu!");
                    return;
                }

                updateRow = -1;
                boolean updated = manager.updateDog(
                        d.getId(), name, age, breed, status, size);

                if (updated) {
                    loadDataIntoTable();
                    updateSummary();

                    nameField.setText("");
                    ageField.setText("");
                    breedField.setText("");

                    JOptionPane.showMessageDialog(null,
                            "Pas uspjesno azuriran!");
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Pas nije pronadjen!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Dob mora biti cijeli broj!");
            }
        });

        deleteButton.addActionListener(e -> {
            updateRow = -1;
            adoptRow = -1;
            int row = dogTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa!");
                return;
            }

            if (deleteRow != row) {
                deleteRow = row;
                JOptionPane.showMessageDialog(null,
                        "Jeste li sigurni da zx`elite izbrisati ovaj karton? Ponovo kliknite Brisi za potvrdu ili Ocisti za odustajanje.");
                return;
            }

            deleteRow = -1;
            Dog d = list.get(row);
            boolean deleted = manager.deleteDog(d.getId());

            if (deleted) {
                loadDataIntoTable();
                updateSummary();

                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Pas uspjesno obrisan!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Pas nije pronadjen!");
            }
        });
        adoptButton.addActionListener(e -> {
            deleteRow = -1;
            updateRow = -1;

            int row = dogTable.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa!");
                return;
            }

            Dog d = list.get(row);

            if (d.getStatus().equals("Udomljen")) {
                adoptRow = -1;
                JOptionPane.showMessageDialog(null,
                        "Pas je vec udomljen!");
                return;
            }

            if (adoptRow != row) {
                adoptRow = row;

                JOptionPane.showMessageDialog(null,
                        "Ponovo kliknite Udomi psa za potvrdu!");
                return;
            }

            adoptRow = -1;
            boolean updated = manager.updateDog(
                    d.getId(),
                    d.getName(),
                    d.getAge(),
                    d.getBreed(),
                    "Udomljen",
                    d.getSize()
            );

            if (updated) {
                loadDataIntoTable();
                updateSummary();

                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Pas uspjesno udomljen!");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Pas nije pronadjen!");
            }
        });
        exportButton.addActionListener(e -> {

            int total = 0;
            int shelter = 0;
            int adopted = 0;
            int treatment = 0;

            int small = 0;
            int medium = 0;
            int large = 0;

            ArrayList<Dog> list = manager.getAllDogs();

            for (Dog d : list) {
                    total = total + 1;

                if (d.getStatus().equals("U sklonistu")) {
                    shelter = shelter + 1;
                }

                if (d.getStatus().equals("Udomljen")) {
                    adopted  = adopted + 1;
                }

                if (d.getStatus().equals("Na lijecenju")) {
                    treatment = treatment + 1;
                }

                if (d.getSize().equals("Mali")) {
                    small  = small + 1;
                }

                if (d.getSize().equals("Srednji")) {
                    medium  = medium + 1;
                }

                if (d.getSize().equals("Veliki")) {
                    large = large + 1;
                }
            }

            String report = "Ukupno pasa: " + total + "\n"
                    + "U skloništu: " + shelter + "\n"
                    + "Udomljeni: " + adopted + "\n"
                    + "Na liječenju: " + treatment + "\n\n"
                    + "Po veličini:\n"
                    + "Mali: " + small + "\n"
                    + "Srednji: " + medium + "\n"
                    + "Veliki: " + large;

            String filePath = "PawPal_izvjestaj.txt";

            try (FileWriter writer = new FileWriter(filePath)) {
                writer.write(report);

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null,
                        "Greska pri pisanju datoteke!");
                return;
            }

            JOptionPane.showMessageDialog(null,
                    "Izvjestaj uspjesno spremljen!");
        });
    }

    private void loadDataIntoTable() {
        loadedRow = -1;
        deleteRow = -1;
        updateRow = -1;
        adoptRow = -1;
        list = manager.getAllDogs();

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

            if (d.getStatus().equals("U sklonistu")) {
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

    private void createUIComponents() {
    }
}
