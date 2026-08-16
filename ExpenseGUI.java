import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ExpenseGUI extends JFrame {

    private JTextField idField;
    private JTextField categoryField;
    private JTextField amountField;
    private JTextField dateField;

    private JTable table;
    private DefaultTableModel model;

    private ExpenseLinkedList expenseList;

    public ExpenseGUI() {

        expenseList = new ExpenseLinkedList();
        FileHandler.loadExpenses(expenseList);

        setTitle("Expense Tracker");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        Font labelFont = new Font("Segoe UI", Font.BOLD, 15);

        inputPanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(Color.GRAY),
                        "Expense Details"));

        JLabel idLabel = new JLabel("Expense ID");
        idLabel.setFont(labelFont);
        inputPanel.add(idLabel);
        idField = new JTextField();
        idField.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        inputPanel.add(idField);

        JLabel idLabel1 = new JLabel("Category");
        idLabel1.setFont(labelFont);
        inputPanel.add(idLabel1);
        categoryField = new JTextField();
        categoryField.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        inputPanel.add(categoryField);

        JLabel idLabel2 = new JLabel("Amount");
        idLabel2.setFont(labelFont);
        inputPanel.add(idLabel2);
        amountField = new JTextField();
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        inputPanel.add(amountField);

        JLabel idLabel3 = new JLabel("Date");
        idLabel3.setFont(labelFont);
        inputPanel.add(idLabel3);
        dateField = new JTextField();
        dateField.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        inputPanel.add(dateField);

        add(inputPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));

        JButton addButton = new JButton("➕ Add");
        JButton deleteButton = new JButton("🗑 Delete");
        JButton searchButton = new JButton("🔍 Search by Id");
        JButton undoButton = new JButton("↩ Undo");
        JButton totalButton = new JButton("💰 Total");
        JButton saveButton = new JButton("💾 Save");
        JButton resetButton = new JButton("⬅️ Reset");
        JButton categorySearchButton = new JButton("🔎 Search Category");
        addButton.setBackground(Color.BLACK);
        addButton.setForeground(Color.WHITE);

        deleteButton.setBackground(Color.BLACK);
        deleteButton.setForeground(Color.WHITE);

        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);

        saveButton.setBackground(Color.BLACK);
        saveButton.setForeground(Color.WHITE);

        undoButton.setBackground(Color.BLACK);
        undoButton.setForeground(Color.WHITE);

        totalButton.setBackground(Color.BLACK);
        totalButton.setForeground(Color.WHITE);

        resetButton.setBackground(Color.BLACK);
        resetButton.setForeground(Color.WHITE);

        categorySearchButton.setBackground(Color.BLACK);
        categorySearchButton.setForeground(Color.WHITE);

        Font emojiFont = new Font("Segoe UI Emoji", Font.BOLD, 14);

        addButton.setFont(emojiFont);
        deleteButton.setFont(emojiFont);
        searchButton.setFont(emojiFont);
        undoButton.setFont(emojiFont);
        totalButton.setFont(emojiFont);
        saveButton.setFont(emojiFont);
        resetButton.setFont(emojiFont);
        categorySearchButton.setFont(emojiFont);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(undoButton);
        buttonPanel.add(totalButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(categorySearchButton);

        add(buttonPanel, BorderLayout.CENTER);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Category");
        model.addColumn("Amount");
        model.addColumn("Date");

        table = new JTable(model);
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }
        table.setRowHeight(30);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Expense Records"));

        scrollPane.setPreferredSize(new Dimension(750, 220));

        add(scrollPane, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                if (expenseList.idExists(id)) {

                    JOptionPane.showMessageDialog(this,
                            "Expense ID already exists.");

                    return;
                }

                String category = categoryField.getText();

                double amount = Double.parseDouble(amountField.getText());

                String date = dateField.getText();

                Expense expense = new Expense(id, category, amount, date);

                expenseList.addExpense(expense);

                refreshTable();

                clearFields();

            }

            catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

            }

        });

        deleteButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                if (expenseList.deleteExpense(id)) {

                    refreshTable();

                    JOptionPane.showMessageDialog(this,
                            "Expense Deleted");

                }

                else {

                    JOptionPane.showMessageDialog(this,
                            "Expense Not Found");

                }

            }

            catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter Valid ID");

            }

        });

        searchButton.addActionListener(e -> {

            try {

                int id = Integer.parseInt(idField.getText());

                Expense expense = expenseList.searchExpense(id);

                if (expense != null) {

                    categoryField.setText(expense.getCategory());

                    amountField.setText(
                            String.valueOf(expense.getAmount()));

                    dateField.setText(expense.getDate());

                }

                else {

                    JOptionPane.showMessageDialog(this,
                            "Expense Not Found");

                }

            }

            catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter Valid ID");

            }

        });
        undoButton.addActionListener(e -> {

            if (expenseList.undoDelete()) {

                refreshTable();

                JOptionPane.showMessageDialog(this,
                        "Last deleted expense restored.");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Nothing to undo.");

            }

        });

        totalButton.addActionListener(e -> {

            double total = expenseList.getTotalExpense();

            JOptionPane.showMessageDialog(this,
                    "Total Expense = ₹" + total);

        });

        saveButton.addActionListener(e -> {

            FileHandler.saveExpenses(expenseList);

            JOptionPane.showMessageDialog(this,
                    "Expenses saved successfully.");

        });
        resetButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete all expenses?",
                    "Reset",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {

                expenseList.clear();

                refreshTable();

                FileHandler.saveExpenses(expenseList);

                clearFields();

                JOptionPane.showMessageDialog(this,
                        "All expenses have been deleted.");

            }

        });

        categorySearchButton.addActionListener(e -> {

            String category = categoryField.getText().trim();

            if (category.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Enter a category.");
                return;
            }

            model.setRowCount(0);

            boolean found = false;

            ArrayList<Expense> expenses = expenseList.getAllExpenses();

            for (Expense expense : expenses) {

                if (expense.getCategory().equalsIgnoreCase(category)) {

                    model.addRow(new Object[] {
                            expense.getId(),
                            expense.getCategory(),
                            expense.getAmount(),
                            expense.getDate()
                    });

                    found = true;
                }
            }

            if (!found) {

                JOptionPane.showMessageDialog(
                        this,
                        "No expenses found for category: " + category);

                refreshTable();
            }
        });
    }

    private void refreshTable() {

        model.setRowCount(0);

        java.util.ArrayList<Expense> expenses = expenseList.getAllExpenses();

        for (Expense expense : expenses) {

            model.addRow(new Object[] {
                    expense.getId(),
                    expense.getCategory(),
                    expense.getAmount(),
                    expense.getDate()
            });

        }

    }

    private void clearFields() {

        idField.setText("");
        categoryField.setText("");
        amountField.setText("");
        dateField.setText("");

        idField.requestFocus();

    }

}