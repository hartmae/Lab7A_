package com.invoice;

import javax.swing.*;
import java.awt.*;

public class InvoiceGUI extends JFrame {

    private JTextField nameField;
    private JTextField streetField;
    private JTextField cityField;
    private JTextField stateField;
    private JTextField zipField;

    private JTextField productField;
    private JTextField priceField;
    private JTextField quantityField;

    private JTextArea displayArea;
    private Invoice invoice;

    public InvoiceGUI() {
        setTitle("Simple Invoice");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(createCustomerPanel(), BorderLayout.NORTH);
        add(createProductPanel(), BorderLayout.CENTER);
        add(createDisplayPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Customer Info"));

        nameField = new JTextField();
        streetField = new JTextField();
        cityField = new JTextField();
        stateField = new JTextField();
        zipField = new JTextField();

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Street:"));
        panel.add(streetField);
        panel.add(new JLabel("City:"));
        panel.add(cityField);
        panel.add(new JLabel("State:"));
        panel.add(stateField);
        panel.add(new JLabel("Zip:"));
        panel.add(zipField);

        JButton createButton = new JButton("Create Invoice");
        createButton.addActionListener(e -> createInvoice());
        panel.add(new JLabel(""));
        panel.add(createButton);

        return panel;
    }

    private JPanel createProductPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Add Product"));

        productField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();

        panel.add(new JLabel("Product Name:"));
        panel.add(productField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        JButton addButton = new JButton("Add Item");
        addButton.addActionListener(e -> addProduct());
        panel.add(new JLabel(""));
        panel.add(addButton);

        return panel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Invoice"));

        displayArea = new JTextArea(15, 40);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(displayArea);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton showButton = new JButton("Show Invoice");
        showButton.addActionListener(e -> showInvoice());
        buttonPanel.add(showButton);

        JButton consoleButton = new JButton("Print to Console");
        consoleButton.addActionListener(e -> printToConsole());
        buttonPanel.add(consoleButton);

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> displayArea.setText(""));
        buttonPanel.add(clearButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void createInvoice() {
        String name = nameField.getText().trim();
        String street = streetField.getText().trim();
        String city = cityField.getText().trim();
        String state = stateField.getText().trim();
        String zip = zipField.getText().trim();

        if (name.isEmpty() || street.isEmpty() || city.isEmpty() || state.isEmpty() || zip.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all customer fields");
            return;
        }

        Address address = new Address(street, city, state, zip);
        Customer customer = new Customer(name, address);
        invoice = new Invoice(customer);

        JOptionPane.showMessageDialog(this, "Invoice created!");
    }

    private void addProduct() {
        if (invoice == null) {
            JOptionPane.showMessageDialog(this, "Please create invoice first");
            return;
        }

        String productName = productField.getText().trim();
        String priceText = priceField.getText().trim();
        String quantityText = quantityField.getText().trim();

        if (productName.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all product fields");
            return;
        }

        try {
            double price = Double.parseDouble(priceText);
            int quantity = Integer.parseInt(quantityText);

            Product product = new Product(productName, price);
            LineItem item = new LineItem(product, quantity);
            invoice.addLineItem(item);

            productField.setText("");
            priceField.setText("");
            quantityField.setText("");

            JOptionPane.showMessageDialog(this, "Product added!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid price or quantity");
        }
    }

    private void showInvoice() {
        if (invoice == null || invoice.getLineItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Invoice is empty");
            return;
        }

        InvoiceFormatter formatter = new InvoiceFormatter();
        displayArea.setText(formatter.format(invoice));
    }

    private void printToConsole() {
        if (invoice == null || invoice.getLineItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Invoice is empty");
            return;
        }

        InvoiceFormatter formatter = new InvoiceFormatter();
        System.out.println("\n" + formatter.format(invoice));
        JOptionPane.showMessageDialog(this, "Printed to console!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InvoiceGUI());
    }
}
