package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import model.RentalCar;
import service.CarService;

public class CarRentalGUI extends JFrame {
    private JTextField txtId;
    private JTextField txtBrand;
    private JTextField txtModel;
    private JComboBox<String> cmbCategory;
    private JTextField txtRate;
    private JComboBox<String> cmbStatus;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JLabel lblTotal;
    private JLabel lblAvailable;
    private JLabel lblRented;

    private JTable carTable;
    private DefaultTableModel tableModel;
    private CarService carService;

    private Color darkNavy = new Color(28, 46, 74);
    private Color bgLight = new Color(243, 246, 250);
    private Color borderGray = new Color(215, 222, 232);
    private Color primaryBlue = new Color(37, 99, 235);
    private Color tealGreen = new Color(15, 118, 110);
    private Color softRed = new Color(220, 38, 38);
    private Color amberGold = new Color(217, 119, 6);
    private Color slateGray = new Color(100, 116, 139);

    public CarRentalGUI() {
        carService = new CarService();

        setTitle("Car Rental Management System");
        setSize(1120, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(14, 14));
        mainPanel.setBackground(bgLight);
        mainPanel.setBorder(new EmptyBorder(0, 0, 16, 0));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(darkNavy);
        headerPanel.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel title = new JLabel("CAR RENTAL MANAGEMENT SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Fleet Inventory & Rental Tracker");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(190, 205, 225));

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 2));
        titleBox.setOpaque(false);
        titleBox.add(title);
        titleBox.add(subtitle);
        headerPanel.add(titleBox, BorderLayout.WEST);

        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 4));
        statsPanel.setOpaque(false);
        lblTotal = createStatBadge("Total: 0", new Color(51, 75, 112));
        lblAvailable = createStatBadge("Available: 0", tealGreen);
        lblRented = createStatBadge("Rented: 0", amberGold);
        statsPanel.add(lblTotal);
        statsPanel.add(lblAvailable);
        statsPanel.add(lblRented);
        headerPanel.add(statsPanel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel formCard = new JPanel(new BorderLayout(0, 12));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(borderGray, 1),
            new EmptyBorder(18, 20, 18, 20)
        ));
        formCard.setPreferredSize(new Dimension(380, 0));

        JLabel formHeading = new JLabel("Vehicle Information");
        formHeading.setFont(new Font("Segoe UI", Font.BOLD, 16));
        formHeading.setForeground(darkNavy);
        formCard.add(formHeading, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(new GridLayout(6, 2, 10, 16));
        fieldsPanel.setBackground(Color.WHITE);
        fieldsPanel.setBorder(new EmptyBorder(8, 0, 8, 0));

        txtId = createStyledField();
        txtBrand = createStyledField();
        txtModel = createStyledField();
        cmbCategory = new JComboBox<>(new String[]{"Sedan", "SUV", "Hatchback", "Crossover", "Luxury"});
        styleCombo(cmbCategory);
        txtRate = createStyledField();
        cmbStatus = new JComboBox<>(new String[]{"Available", "Rented", "Maintenance"});
        styleCombo(cmbStatus);

        fieldsPanel.add(createLabel("Vehicle ID:"));
        fieldsPanel.add(txtId);
        fieldsPanel.add(createLabel("Brand:"));
        fieldsPanel.add(txtBrand);
        fieldsPanel.add(createLabel("Model:"));
        fieldsPanel.add(txtModel);
        fieldsPanel.add(createLabel("Category:"));
        fieldsPanel.add(cmbCategory);
        fieldsPanel.add(createLabel("Daily Rate (BDT):"));
        fieldsPanel.add(txtRate);
        fieldsPanel.add(createLabel("Status:"));
        fieldsPanel.add(cmbStatus);

        formCard.add(fieldsPanel, BorderLayout.CENTER);

        JPanel tableCard = new JPanel(new BorderLayout(0, 10));
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(borderGray, 1),
            new EmptyBorder(18, 20, 18, 20)
        ));

        JLabel tableHeading = new JLabel("Fleet Records");
        tableHeading.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tableHeading.setForeground(darkNavy);
        tableCard.add(tableHeading, BorderLayout.NORTH);

        String[] columns = {"Vehicle ID", "Brand", "Model", "Category", "Daily Rate", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        carTable = new JTable(tableModel);
        carTable.setRowHeight(32);
        carTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        carTable.setGridColor(new Color(230, 235, 242));
        carTable.setSelectionBackground(new Color(219, 234, 254));
        carTable.setSelectionForeground(darkNavy);
        carTable.setShowVerticalLines(false);
        carTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        carTable.getTableHeader().setBackground(new Color(238, 242, 248));
        carTable.getTableHeader().setForeground(darkNavy);
        carTable.getTableHeader().setPreferredSize(new Dimension(0, 36));

        carTable.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(new Font("Segoe UI", Font.BOLD, 12));
                String status = value == null ? "" : value.toString();
                if (!isSelected) {
                    if ("Available".equalsIgnoreCase(status)) {
                        setForeground(new Color(21, 128, 61));
                    } else if ("Rented".equalsIgnoreCase(status)) {
                        setForeground(new Color(180, 83, 9));
                    } else {
                        setForeground(new Color(185, 28, 28));
                    }
                    setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                }
                return this;
            }
        });

        JScrollPane scrollPane = new JScrollPane(carTable);
        scrollPane.setBorder(new LineBorder(borderGray, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(16, 0));
        centerPanel.setBackground(bgLight);
        centerPanel.setBorder(new EmptyBorder(0, 20, 0, 20));
        centerPanel.add(formCard, BorderLayout.WEST);
        centerPanel.add(tableCard, BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 12, 0));
        buttonPanel.setBackground(bgLight);
        buttonPanel.setBorder(new EmptyBorder(0, 20, 0, 20));

        btnAdd = createButton("Add Car", primaryBlue);
        btnUpdate = createButton("Update", tealGreen);
        btnDelete = createButton("Delete", softRed);
        btnSearch = createButton("Search", amberGold);
        btnClear = createButton("Clear", slateGray);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        btnAdd.addActionListener(e -> addCar());
        btnUpdate.addActionListener(e -> updateCar());
        btnDelete.addActionListener(e -> deleteCar());
        btnSearch.addActionListener(e -> searchCar());
        btnClear.addActionListener(e -> clearFields());

        carTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedCar();
            }
        });

        refreshTable();
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(55, 65, 81));
        return lbl;
    }

    private JLabel createStatBadge(String text, Color bg) {
        JLabel lbl = new JLabel(text);
        lbl.setOpaque(true);
        lbl.setBackground(bg);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setBorder(new EmptyBorder(6, 12, 6, 12));
        return lbl;
    }

    private JTextField createStyledField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(borderGray, 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        return field;
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(0, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void addCar() {
        if (!validateFields()) {
            return;
        }
        String id = txtId.getText().trim();
        String brand = txtBrand.getText().trim();
        String model = txtModel.getText().trim();
        String category = (String) cmbCategory.getSelectedItem();
        double rate = Double.parseDouble(txtRate.getText().trim());
        String status = (String) cmbStatus.getSelectedItem();

        RentalCar car = new RentalCar(id, brand, model, category, rate, status);
        if (carService.addCar(car)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Car added successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Vehicle ID already exists!");
        }
    }

    private void searchCar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Vehicle ID.");
            return;
        }
        RentalCar car = carService.searchCar(id);
        if (car != null) {
            txtBrand.setText(car.getBrand());
            txtModel.setText(car.getModelName());
            cmbCategory.setSelectedItem(car.getCategory());
            txtRate.setText(String.valueOf(car.getDailyRate()));
            cmbStatus.setSelectedItem(car.getStatus());
            JOptionPane.showMessageDialog(this, "Car found!");
        } else {
            JOptionPane.showMessageDialog(this, "Car not found!");
        }
    }

    private void updateCar() {
        if (!validateFields()) {
            return;
        }
        String id = txtId.getText().trim();
        String brand = txtBrand.getText().trim();
        String model = txtModel.getText().trim();
        String category = (String) cmbCategory.getSelectedItem();
        double rate = Double.parseDouble(txtRate.getText().trim());
        String status = (String) cmbStatus.getSelectedItem();

        if (carService.updateCar(id, brand, model, category, rate, status)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Car updated successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Car not found!");
        }
    }

    private void deleteCar() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a Vehicle ID.");
            return;
        }
        if (carService.searchCar(id) == null) {
            JOptionPane.showMessageDialog(this, "Car not found!");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this car?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );
        if (choice == JOptionPane.YES_OPTION) {
            carService.deleteCar(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Car deleted successfully!");
            clearFields();
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtBrand.setText("");
        txtModel.setText("");
        cmbCategory.setSelectedIndex(0);
        txtRate.setText("");
        cmbStatus.setSelectedIndex(0);
        carTable.clearSelection();
    }

    private boolean validateFields() {
        String id = txtId.getText().trim();
        String brand = txtBrand.getText().trim();
        String model = txtModel.getText().trim();
        String rateText = txtRate.getText().trim();

        if (id.isEmpty() || brand.isEmpty() || model.isEmpty() || rateText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }
        try {
            double rate = Double.parseDouble(rateText);
            if (rate <= 0) {
                JOptionPane.showMessageDialog(this, "Daily rate must be greater than 0.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for Daily Rate.");
            return false;
        }
        return true;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (RentalCar c : carService.getAllCars()) {
            Object[] row = {
                c.getVehicleId(),
                c.getBrand(),
                c.getModelName(),
                c.getCategory(),
                String.format("%.2f", c.getDailyRate()),
                c.getStatus()
            };
            tableModel.addRow(row);
        }
        lblTotal.setText("Total: " + carService.getAllCars().size());
        lblAvailable.setText("Available: " + carService.countByStatus("Available"));
        lblRented.setText("Rented: " + carService.countByStatus("Rented"));
    }

    private void loadSelectedCar() {
        int selectedRow = carTable.getSelectedRow();
        if (selectedRow >= 0) {
            txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtBrand.setText(tableModel.getValueAt(selectedRow, 1).toString());
            txtModel.setText(tableModel.getValueAt(selectedRow, 2).toString());
            cmbCategory.setSelectedItem(tableModel.getValueAt(selectedRow, 3).toString());
            txtRate.setText(tableModel.getValueAt(selectedRow, 4).toString());
            cmbStatus.setSelectedItem(tableModel.getValueAt(selectedRow, 5).toString());
        }
    }
}
