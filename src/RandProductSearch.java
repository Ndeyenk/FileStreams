import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame {
    private JTextField searchField;
    private JTextArea resultsArea;
    private final int RECORD_SIZE = 240;

    public RandProductSearch() {
        setTitle("Random Product Search");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Search Name:"));
        searchField = new JTextField(20);
        topPanel.add(searchField);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> performSearch());
        topPanel.add(searchButton);
        add(topPanel, BorderLayout.NORTH);

        resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        add(new JScrollPane(resultsArea), BorderLayout.CENTER);

        setVisible(true);
    }

    private void performSearch() {
        resultsArea.setText("");
        String query = searchField.getText().toLowerCase().trim();

        try (RandomAccessFile raf = new RandomAccessFile("ProductData.dat", "r")) {
            long numRecords = raf.length() / RECORD_SIZE;

            for (int i = 0; i < numRecords; i++) {
                raf.seek(i * RECORD_SIZE);
                String id = readFixedString(raf, 6);
                String name = readFixedString(raf, 35);
                String desc = readFixedString(raf, 75);
                double cost = raf.readDouble();

                if (name.toLowerCase().contains(query)) {
                    resultsArea.append("ID: " + id.trim() + " | Name: " + name.trim() +
                            " | Desc: " + desc.trim() + " | Cost: $" + cost + "\n");
                }
            }
        } catch (IOException ex) {
            resultsArea.setText("File not found.");
        }
    }

    private String readFixedString(RandomAccessFile raf, int length) throws IOException {
        char[] chars = new char[length];
        for (int i = 0; i < length; i++) {
            chars[i] = raf.readChar();
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}