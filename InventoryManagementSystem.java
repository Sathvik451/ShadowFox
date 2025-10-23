import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Item {
    private int id;
    private String name;
    private int quantity;
    private double price;

    public Item(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    public void setName(String name) { this.name = name; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
}

public class InventoryManagementSystem extends JFrame {
    private ArrayList<Item> inventory = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField txtId, txtName, txtQuantity, txtPrice;

    public InventoryManagementSystem() {
        setTitle("Inventory Management System");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Item Details"));

        txtId = new JTextField();
        txtName = new JTextField();
        txtQuantity = new JTextField();
        txtPrice = new JTextField();

        inputPanel.add(new JLabel("Item ID:"));
        inputPanel.add(txtId);
        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(txtName);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(txtQuantity);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(txtPrice);

        JPanel buttonPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        String[] columns = {"Item ID", "Name", "Quantity", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        btnAdd.addActionListener(e -> addItem());
        btnUpdate.addActionListener(e -> updateItem());
        btnDelete.addActionListener(e -> deleteItem());
        btnClear.addActionListener(e -> clearFields());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    txtId.setText(tableModel.getValueAt(row, 0).toString());
                    txtName.setText(tableModel.getValueAt(row, 1).toString());
                    txtQuantity.setText(tableModel.getValueAt(row, 2).toString());
                    txtPrice.setText(tableModel.getValueAt(row, 3).toString());
                    txtId.setEditable(false);
                }
            }
        });
    }

    private void addItem() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            int quantity = Integer.parseInt(txtQuantity.getText());
            double price = Double.parseDouble(txtPrice.getText());

            for (Item i : inventory) {
                if (i.getId() == id) {
                    JOptionPane.showMessageDialog(this, "Item ID already exists!");
                    return;
                }
            }

            Item item = new Item(id, name, quantity, price);
            inventory.add(item);
            tableModel.addRow(new Object[]{id, name, quantity, price});
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter valid data!");
        }
    }

    private void updateItem() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to update!");
            return;
        }

        try {
            String name = txtName.getText();
            int quantity = Integer.parseInt(txtQuantity.getText());
            double price = Double.parseDouble(txtPrice.getText());
            int id = Integer.parseInt(txtId.getText());

            for (Item i : inventory) {
                if (i.getId() == id) {
                    i.setName(name);
                    i.setQuantity(quantity);
                    i.setPrice(price);
                    break;
                }
            }

            tableModel.setValueAt(name, selectedRow, 1);
            tableModel.setValueAt(quantity, selectedRow, 2);
            tableModel.setValueAt(price, selectedRow, 3);
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void deleteItem() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to delete!");
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
        inventory.removeIf(i -> i.getId() == id);
        tableModel.removeRow(selectedRow);
        clearFields();
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtQuantity.setText("");
        txtPrice.setText("");
        txtId.setEditable(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InventoryManagementSystem().setVisible(true));
    }
}
