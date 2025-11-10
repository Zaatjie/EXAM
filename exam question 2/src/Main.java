import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Main extends JFrame{
    private JTextArea displayArea;
    private JLabel yearsLabel;
    private final int SALES_LIMIT = 500;
    private int [][] productSales = {
            {200,150,700},
            {250,200,600}
    };
    public Main(){
                setTitle("PRoduct Sales Application");
                setSize(450,350);
                setDefaultCloseOperation(EXIT_ON_CLOSE);
                setLayout(new FlowLayout());
                JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");
                displayArea = new JTextArea(10,35);
                displayArea.setEditable(false);
                yearsLabel = new JLabel("Years Processed: 0");

                JMenuBar menuBar= new JMenuBar();
                JMenu filemenu= new JMenu("File");
                JMenuItem exitItem = new JMenuItem("exit");
                                            filemenu.add(exitItem);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        JMenuItem clearItem = new JMenuItem("Clear");
        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

                            menuBar.add(filemenu);
                            menuBar.add(toolsMenu);
                            setJMenuBar(menuBar);
                            add(loadButton);
                             add(saveButton);
                                 add(new JScrollPane(displayArea));
                              add(yearsLabel);


        loadButton.addActionListener(h -> loadProductData());
        saveButton.addActionListener(h -> saveProductData());

        exitItem.addActionListener(h -> System.exit(0));
        loadItem.addActionListener(h -> loadProductData());
        saveItem.addActionListener(e -> saveProductData());
        clearItem.addActionListener(e -> clearData());
    }
    private void loadProductData() {
        int totalSales = 0;
        int count = 0;
        int overLimit = 0;
        int underLimit = 0;
        int yearsProcessed = productSales.length;

        for (int[] year : productSales) {
            for (int sale : year) {
                totalSales += sale;
                count++;
                if (sale > SALES_LIMIT) {
                    overLimit++;
                } else {
                    underLimit++;
                }
            }
        }
        double averageSales = (double) totalSales / count;

        StringBuilder sb = new StringBuilder();
        sb.append("*******************************\n");
        sb.append("DATA LOG\n");
        sb.append("*******************************\n");
        sb.append("Total Sales: " + totalSales + "\n");
        sb.append("Average Sales: " + (int) averageSales + "\n");
        sb.append("Sales over limit: " + overLimit + "\n");
        sb.append("Sales under limit: " + underLimit + "\n");
        sb.append("*******************************\n");

        displayArea.setText(sb.toString());
        yearsLabel.setText("Years Processed: " + yearsProcessed);
    }
    private void saveProductData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("data.txt"))) {
            writer.print(displayArea.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file.");
        }
    }
    private void clearData() {
        displayArea.setText("");
        yearsLabel.setText("Years Processed: 0");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}

