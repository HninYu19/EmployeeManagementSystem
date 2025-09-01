import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class Employee {
  private String name;
  private int id;
  private double salary;
  private String department;

  public Employee(int id, String name, double salary, String department) {
    this.id = id;
    this.name = name;
    this.salary = salary;
    this.department = department;
  }

  // Getter
  public int getId() { return id; }
  public String getName() { return name; }
  public double getSalary() { return salary; }
  public String getDepartment() { return department; }

  // Setter
  public void setName(String name) { this.name = name; }
  public void setSalary(double salary) { this.salary = salary; }
  public void setDepartment(String department) { this.department = department; }

  public Object[] toTableRow() {
    return new Object[] {id, name, salary, department};
  }
}

public class EmployeeManagementSystemGUI {
  private static ArrayList<Employee> employees = new ArrayList<>();
  private static int nextId = 1;
  private static DefaultTableModel tableModel;

  public static void main(String[] args) {
    // Create the main frame
    JFrame frame = new JFrame("Employee Management System");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(800, 600);
    frame.setLayout(new BorderLayout());

    // Create table model
    String[] columnNames = {"ID", "Name", "Salary", "Department"};
    tableModel = new DefaultTableModel(columnNames, 0);

    // Create table
    JTable employeeTable = new JTable(tableModel);
    employeeTable.setFillsViewportHeight(true);
    JScrollPane scrollPane = new JScrollPane(employeeTable);

    // Create buttons panel
    JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 5, 5));

    // Add Employee Button
    JButton addButton = new JButton("Add Employee");
    addButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        addEmployee();
        refreshTable();
      }
    });

    // View All Button
    JButton viewAllButton = new JButton("View All");
    viewAllButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        refreshTable();
      }
    });

    // View by ID Button
    JButton viewByIdButton = new JButton("View by ID");
    viewByIdButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        viewEmployeeById();
      }
    });

    // Update Button
    JButton updateButton = new JButton("Update");
    updateButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        updateEmployee();
        refreshTable();
      }
    });

    // Delete Button
    JButton deleteButton = new JButton("Delete");
    deleteButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        deleteEmployee();
        refreshTable();
      }
    });

    buttonPanel.add(addButton);
    buttonPanel.add(viewAllButton);
    buttonPanel.add(viewByIdButton);
    buttonPanel.add(updateButton);
    buttonPanel.add(deleteButton);

    // Add components to frame
    frame.add(buttonPanel, BorderLayout.NORTH);
    frame.add(scrollPane, BorderLayout.CENTER);

    // Display the frame
    frame.setVisible(true);
  }

  private static void addEmployee() {
    JPanel panel = new JPanel(new GridLayout(4, 2));
    JTextField nameField = new JTextField();
    JTextField salaryField = new JTextField();
    JTextField departmentField = new JTextField();

    panel.add(new JLabel("Name:"));
    panel.add(nameField);
    panel.add(new JLabel("Salary:"));
    panel.add(salaryField);
    panel.add(new JLabel("Department:"));
    panel.add(departmentField);

    int result = JOptionPane.showConfirmDialog(null, panel, "Add New Employee",
                                               JOptionPane.OK_CANCEL_OPTION,
                                               JOptionPane.PLAIN_MESSAGE);

    if (result == JOptionPane.OK_OPTION) {
      try {
        String name = nameField.getText();
        double salary = Double.parseDouble(salaryField.getText());
        String department = departmentField.getText();

        Employee employee = new Employee(nextId++, name, salary, department);
        employees.add(employee);
        JOptionPane.showMessageDialog(
            null, "Employee added successfully with ID: " + employee.getId());
      } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(
            null, "Invalid salary format. Please enter a valid number.",
            "Error", JOptionPane.ERROR_MESSAGE);
      }
    }
  }

  private static void viewEmployeeById() {
    String idString = JOptionPane.showInputDialog("Enter employee ID:");
    if (idString == null || idString.trim().isEmpty())
      return;

    try {
      int id = Integer.parseInt(idString);
      Employee employee = findEmployeeById(id);

      if (employee != null) {
        // Clear the table
        tableModel.setRowCount(0);
        // Add only the matching employee
        tableModel.addRow(employee.toTableRow());
      } else {
        JOptionPane.showMessageDialog(
            null, "Employee with ID " + id + " not found.", "Not Found",
            JOptionPane.INFORMATION_MESSAGE);
      }
    } catch (NumberFormatException e) {
      JOptionPane.showMessageDialog(
          null, "Invalid ID format. Please enter a valid number.", "Error",
          JOptionPane.ERROR_MESSAGE);
    }
  }

  private static void updateEmployee() {
    String idString =
        JOptionPane.showInputDialog("Enter employee ID to update:");
    if (idString == null || idString.trim().isEmpty())
      return;

    try {
      int id = Integer.parseInt(idString);
      Employee employee = findEmployeeById(id);

      if (employee == null) {
        JOptionPane.showMessageDialog(
            null, "Employee with ID " + id + " not found.", "Not Found",
            JOptionPane.INFORMATION_MESSAGE);
        return;
      }

      JPanel panel = new JPanel(new GridLayout(4, 2));
      JTextField nameField = new JTextField(employee.getName());
      JTextField salaryField =
          new JTextField(String.valueOf(employee.getSalary()));
      JTextField departmentField = new JTextField(employee.getDepartment());

      panel.add(new JLabel("Name:"));
      panel.add(nameField);
      panel.add(new JLabel("Salary:"));
      panel.add(salaryField);
      panel.add(new JLabel("Department:"));
      panel.add(departmentField);

      int result = JOptionPane.showConfirmDialog(null, panel, "Update Employee",
                                                 JOptionPane.OK_CANCEL_OPTION,
                                                 JOptionPane.PLAIN_MESSAGE);

      if (result == JOptionPane.OK_OPTION) {
        employee.setName(nameField.getText());
        try {
          employee.setSalary(Double.parseDouble(salaryField.getText()));
        } catch (NumberFormatException e) {
          JOptionPane.showMessageDialog(
              null, "Invalid salary format. Salary not updated.", "Error",
              JOptionPane.ERROR_MESSAGE);
        }
        employee.setDepartment(departmentField.getText());
        JOptionPane.showMessageDialog(null, "Employee updated successfully.");
      }
    } catch (NumberFormatException e) {
      JOptionPane.showMessageDialog(
          null, "Invalid ID format. Please enter a valid number.", "Error",
          JOptionPane.ERROR_MESSAGE);
    }
  }

  private static void deleteEmployee() {
    String idString =
        JOptionPane.showInputDialog("Enter employee ID to delete:");
    if (idString == null || idString.trim().isEmpty())
      return;

    try {
      int id = Integer.parseInt(idString);
      Employee employee = findEmployeeById(id);

      if (employee != null) {
        int confirm = JOptionPane.showConfirmDialog(
            null,
            "Are you sure you want to delete employee with ID " + id + "?",
            "Confirm Deletion", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
          employees.remove(employee);
          JOptionPane.showMessageDialog(null, "Employee with ID " + id +
                                                  " deleted successfully.");
        }
      } else {
        JOptionPane.showMessageDialog(
            null, "Employee with ID " + id + " not found.", "Not Found",
            JOptionPane.INFORMATION_MESSAGE);
      }
    } catch (NumberFormatException e) {
      JOptionPane.showMessageDialog(
          null, "Invalid ID format. Please enter a valid number.", "Error",
          JOptionPane.ERROR_MESSAGE);
    }
  }

  private static Employee findEmployeeById(int id) {
    for (Employee emp : employees) {
      if (emp.getId() == id) {
        return emp;
      }
    }
    return null;
  }

  private static void refreshTable() {
    // Clear the table
    tableModel.setRowCount(0);
    // Add all employees to the table
    for (Employee emp : employees) {
      tableModel.addRow(emp.toTableRow());
    }
  }
}