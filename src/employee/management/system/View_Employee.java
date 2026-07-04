package employee.management.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class View_Employee extends JFrame implements ActionListener {

    private static final Logger LOGGER = Logger.getLogger(View_Employee.class.getName());

    // Class fields
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JButton searchButton;
    private JButton printButton;
    private JButton updateButton;
    private JScrollPane scrollPane;
    private conn databaseConnection;

    // Constructor
    public View_Employee() {
        initializeUI();
        setLayout(null);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setTitle("View Employees");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    // Initialize all UI components
    private void initializeUI() {
        // Database connection
        try {
            databaseConnection = new conn();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to connect to database", e);
            JOptionPane.showMessageDialog(this,
                    "Database connection failed! Please check your configuration.",
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Table setup
        tableModel = new DefaultTableModel();
        employeeTable = new JTable(tableModel);
        loadEmployeeData();

        // Scroll Pane
        scrollPane = new JScrollPane(employeeTable);
        scrollPane.setBounds(20, 100, 950, 500);
        add(scrollPane);

        // Buttons
        searchButton = new JButton("Search");
        searchButton.setBounds(20, 50, 100, 30);
        searchButton.addActionListener(this);
        add(searchButton);

        printButton = new JButton("Print");
        printButton.setBounds(130, 50, 100, 30);
        printButton.addActionListener(this);
        add(printButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(240, 50, 100, 30);
        updateButton.addActionListener(this);
        add(updateButton);
    }

    // Load employee data from database
    private void loadEmployeeData() {
        try {
            String query = "SELECT * FROM employee";
            ResultSet resultSet = databaseConnection.statement.executeQuery(query);

            // Clear existing data
            tableModel.setRowCount(0);
            tableModel.setColumnCount(0);

            // Get column names
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                tableModel.addColumn(metaData.getColumnName(i));
            }

            // Add rows
            while (resultSet.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = resultSet.getObject(i);
                }
                tableModel.addRow(row);
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error loading employee data", e);
            JOptionPane.showMessageDialog(this,
                    "Failed to load employee data: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Action listener for button clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            handleSearch();
        } else if (e.getSource() == printButton) {
            handlePrint();
        } else if (e.getSource() == updateButton) {
            handleUpdate();
        }
    }

    // Search for specific employee
    private void handleSearch() {
        String employeeId = JOptionPane.showInputDialog(this,
                "Enter Employee ID to search:",
                "Search Employee",
                JOptionPane.QUESTION_MESSAGE);

        if (employeeId != null && !employeeId.trim().isEmpty()) {
            searchEmployeeById(employeeId.trim());
        }
    }

    // ✅ FIXED: Search by ID - using "con" instead of "connection"
    private void searchEmployeeById(String id) {
        try {
            // Clear existing data
            tableModel.setRowCount(0);

            // ✅ FIXED: databaseConnection.con (not databaseConnection.connection)
            String query = "SELECT * FROM employee WHERE empId = ?";
            PreparedStatement pstmt = databaseConnection.con.prepareStatement(query);
            pstmt.setString(1, id);
            ResultSet resultSet = pstmt.executeQuery();

            // Get column metadata
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();

            // Add columns if table is empty
            if (tableModel.getColumnCount() == 0) {
                for (int i = 1; i <= columnCount; i++) {
                    tableModel.addColumn(metaData.getColumnName(i));
                }
            }

            // Add rows
            while (resultSet.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = resultSet.getObject(i);
                }
                tableModel.addRow(row);
            }

            if (tableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                        "No employee found with ID: " + id,
                        "Not Found",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error searching for employee: " + id, e);
            JOptionPane.showMessageDialog(this,
                    "Search failed: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Print the table
    private void handlePrint() {
        try {
            boolean printed = employeeTable.print();
            if (printed) {
                JOptionPane.showMessageDialog(this,
                        "Printing completed successfully!",
                        "Print Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (java.awt.print.PrinterException e) {
            LOGGER.log(Level.SEVERE, "Printing failed", e);
            JOptionPane.showMessageDialog(this,
                    "Printing failed: " + e.getMessage(),
                    "Print Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Open Update Employee window
    private void handleUpdate() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an employee to update by clicking on a row.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Get the ID from selected row (adjust column index based on your database)
        String employeeId = employeeTable.getValueAt(selectedRow, 0).toString();

        // Open UpdateEmployee window
        new UpdateEmployee(employeeId);
        dispose();
    }

    // Refresh data
    public void refreshData() {
        loadEmployeeData();
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new View_Employee();
        });
    }
}