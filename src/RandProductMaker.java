import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame {
    private JTextField nameField, descField, idField, costField, countField;
    private int recordCount = 0;

    public RandProductMaker() {
        setTitle("Random Product Maker");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2));

        add(new JLabel("ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Description:"));
        descField = new JTextField();
        add(descField);

        add(new JLabel("Cost:"));
        costField = new JTextField();
        add(costField);

        add(new JLabel("Record Count:"));
        countField = new JTextField("0");
        countField.setEditable(false);
        add(countField);

        JButton addButton = new JButton("Add Record");
        addButton.addActionListener(e -> addRecord());
        add(addButton);

        JButton quitButton = new JButton("Quit");
        quitButton.addActionListener(e -> System.exit(0));
        add(quitButton);

        setVisible(true);
    }

    private void addRecord() {
        if (idField.getText().isEmpty() || nameField.getText().isEmpty() ||
                descField.getText().isEmpty() || costField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all fields!");
            return;
        }

        try (RandomAccessFile raf = new RandomAccessFile("ProductData.dat", "rw")) {
            raf.seek(raf.length());
            Product p = new Product(idField.getText(), nameField.getText(),
                    descField.getText(), Double.parseDouble(costField.getText()));

            raf.writeChars(p.toRandomAccessFormat());
            raf.writeDouble(p.getCost());

            recordCount++;
            countField.setText(String.valueOf(recordCount));

            idField.setText("");
            nameField.setText("");
            descField.setText("");
            costField.setText("");
        } catch (IOException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RandProductMaker();
    }
}