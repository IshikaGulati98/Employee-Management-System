package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

// Remove unused imports
// import com.toedter.calendar.JDateChooser;  // ❌ REMOVE THIS - NOT USED

public class UpdateEmployee extends JFrame implements ActionListener {

    // All JTextField fields (editable)
    JTextField tfname, taddress, tphone, temail, tsalary, tdesignation, teducation;

    // JLabel fields (non-editable - display only)
    JLabel tnameLabel, tdobLabel, taadharLabel, tempidLabel;

    JButton updateBtn, backBtn;
    String empNumber;

    UpdateEmployee(String number) {
        this.empNumber = number;
        getContentPane().setBackground(new Color(163, 255, 188));

        JLabel heading = new JLabel("Update Employee Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);

        // ====== NAME (Non-editable - Display Only) ======
        JLabel name = new JLabel("Name");
        name.setBounds(50, 150, 150, 30);
        name.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(name);

        tnameLabel = new JLabel();  // ✅ JLabel for display
        tnameLabel.setBounds(200, 150, 200, 30);
        tnameLabel.setFont(new Font("SAN_SERIF", Font.BOLD, 16));
        tnameLabel.setForeground(Color.BLUE);
        add(tnameLabel);

        // ====== FATHER'S NAME (Editable) ======
        JLabel fname = new JLabel("Father's Name");
        fname.setBounds(400, 150, 150, 30);
        fname.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(fname);

        tfname = new JTextField();  // ✅ JTextField for editing
        tfname.setBounds(600, 150, 200, 30);
        tfname.setBackground(new Color(177, 252, 197));
        add(tfname);

        // ====== DATE OF BIRTH (Non-editable - Display Only) ======
        JLabel dob = new JLabel("Date Of Birth");
        dob.setBounds(50, 200, 150, 30);
        dob.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(dob);

        tdobLabel = new JLabel();  // ✅ JLabel for display
        tdobLabel.setBounds(200, 200, 200, 30);
        tdobLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        tdobLabel.setForeground(Color.BLUE);
        add(tdobLabel);

        // ====== SALARY (Editable) ======
        JLabel salary = new JLabel("Salary");
        salary.setBounds(400, 200, 150, 30);
        salary.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(salary);

        tsalary = new JTextField();  // ✅ JTextField for editing
        tsalary.setBounds(600, 200, 200, 30);
        tsalary.setBackground(new Color(177, 252, 197));
        add(tsalary);

        // ====== ADDRESS (Editable) ======
        JLabel address = new JLabel("Address");
        address.setBounds(50, 250, 150, 30);
        address.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(address);

        taddress = new JTextField();  // ✅ JTextField for editing
        taddress.setBounds(200, 250, 200, 30);
        taddress.setBackground(new Color(177, 252, 197));
        add(taddress);

        // ====== PHONE (Editable) ======
        JLabel phone = new JLabel("Phone");
        phone.setBounds(400, 250, 150, 30);
        phone.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(phone);

        tphone = new JTextField();  // ✅ JTextField for editing
        tphone.setBounds(600, 250, 200, 30);
        tphone.setBackground(new Color(177, 252, 197));
        add(tphone);

        // ====== EMAIL (Editable) ======
        JLabel email = new JLabel("Email");
        email.setBounds(50, 300, 150, 30);
        email.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(email);

        temail = new JTextField();  // ✅ JTextField for editing
        temail.setBounds(200, 300, 200, 30);
        temail.setBackground(new Color(177, 252, 197));
        add(temail);

        // ====== EDUCATION (Editable) ======
        JLabel education = new JLabel("Highest Education");
        education.setBounds(400, 300, 150, 30);
        education.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(education);

        teducation = new JTextField();  // ✅ JTextField for editing
        teducation.setBounds(600, 300, 200, 30);
        teducation.setBackground(new Color(177, 252, 197));
        add(teducation);

        // ====== DESIGNATION (Editable) ======
        JLabel designation = new JLabel("Designation");
        designation.setBounds(50, 350, 150, 30);
        designation.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(designation);

        tdesignation = new JTextField();  // ✅ JTextField for editing
        tdesignation.setBounds(200, 350, 200, 30);
        tdesignation.setBackground(new Color(177, 252, 197));
        add(tdesignation);

        // ====== AADHAR (Non-editable - Display Only) ======
        JLabel aadhar = new JLabel("Aadhar Number");
        aadhar.setBounds(400, 350, 150, 30);
        aadhar.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(aadhar);

        taadharLabel = new JLabel();  // ✅ JLabel for display
        taadharLabel.setBounds(600, 350, 200, 30);
        taadharLabel.setFont(new Font("SAN_SERIF", Font.BOLD, 16));
        taadharLabel.setForeground(Color.BLUE);
        add(taadharLabel);

        // ====== EMPLOYEE ID (Non-editable - Display Only) ======
        JLabel empid = new JLabel("Employee ID");
        empid.setBounds(50, 400, 150, 30);
        empid.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(empid);

        tempidLabel = new JLabel();  // ✅ JLabel for display
        tempidLabel.setBounds(200, 400, 200, 30);
        tempidLabel.setFont(new Font("SAN_SARIF", Font.BOLD, 20));
        tempidLabel.setForeground(Color.RED);
        add(tempidLabel);

        // ====== BUTTONS ======
        updateBtn = new JButton("UPDATE");
        updateBtn.setBounds(450, 550, 150, 40);
        updateBtn.setBackground(Color.BLACK);
        updateBtn.setForeground(Color.WHITE);
        updateBtn.addActionListener(this);
        add(updateBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(250, 550, 150, 40);
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        // ====== LOAD EXISTING DATA ======
        loadEmployeeData();

        setSize(900, 700);
        setLayout(null);
        setLocation(300, 50);
        setVisible(true);
    }

    // ====== METHOD TO LOAD EMPLOYEE DATA ======
    private void loadEmployeeData() {
        try {
            conn c = new conn();
            String query = "SELECT * FROM employee WHERE empId = '" + empNumber + "'";
            ResultSet resultSet = c.statement.executeQuery(query);

            if (resultSet.next()) {
                // Display-only fields (JLabel)
                tnameLabel.setText(resultSet.getString("name"));
                tdobLabel.setText(resultSet.getString("dob"));
                taadharLabel.setText(resultSet.getString("addhar"));
                tempidLabel.setText(resultSet.getString("empId"));

                // Editable fields (JTextField)
                tfname.setText(resultSet.getString("fname"));
                taddress.setText(resultSet.getString("address"));
                tsalary.setText(resultSet.getString("salary"));
                tphone.setText(resultSet.getString("phone"));
                temail.setText(resultSet.getString("email"));
                teducation.setText(resultSet.getString("education"));
                tdesignation.setText(resultSet.getString("designation"));
            } else {
                JOptionPane.showMessageDialog(this,
                        "Employee not found with ID: " + empNumber,
                        "Not Found",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error loading employee data: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ====== ACTION PERFORMED ======
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateBtn) {
            handleUpdate();
        } else if (e.getSource() == backBtn) {
            handleBack();
        }
    }

    // ====== HANDLE UPDATE ======
    private void handleUpdate() {
        // Get values from editable fields
        String fname = tfname.getText().trim();
        String salary = tsalary.getText().trim();
        String address = taddress.getText().trim();
        String phone = tphone.getText().trim();
        String email = temail.getText().trim();
        String education = teducation.getText().trim();
        String designation = tdesignation.getText().trim();

        // Validation
        if (fname.isEmpty() || salary.isEmpty() || address.isEmpty() ||
                phone.isEmpty() || email.isEmpty() || designation.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            conn c = new conn();
            String query = "UPDATE employee SET " +
                    "fname = '" + fname + "', " +
                    "salary = '" + salary + "', " +
                    "address = '" + address + "', " +
                    "phone = '" + phone + "', " +
                    "email = '" + email + "', " +
                    "education = '" + education + "', " +
                    "designation = '" + designation + "' " +
                    "WHERE empId = '" + empNumber + "'";

            int result = c.statement.executeUpdate(query);

            if (result > 0) {
                JOptionPane.showMessageDialog(null,
                        "Employee details updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                setVisible(false);
                new Main_class();
            } else {
                JOptionPane.showMessageDialog(this,
                        "No changes made. Update failed.",
                        "Update Failed",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error updating employee: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ====== HANDLE BACK ======
    private void handleBack() {
        setVisible(false);
        new View_Employee();
    }

    public static void main(String[] args) {
        new UpdateEmployee("");
    }
}