import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "expenses.txt";

    // Save all expenses to file
    public static void saveExpenses(ExpenseLinkedList list) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            ArrayList<Expense> expenses = list.getAllExpenses();

            for (Expense expense : expenses) {

                writer.write(expense.toString());
                writer.newLine();

            }

        } catch (IOException e) {

            e.printStackTrace();

        }
    }

    // Load expenses from file
    public static void loadExpenses(ExpenseLinkedList list) {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String category = data[1];
                double amount = Double.parseDouble(data[2]);
                String date = data[3];

                Expense expense = new Expense(id, category, amount, date);

                list.addExpense(expense);

            }

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

}