// import java.util.ArrayList;
// import java.util.Stack;

// public class ExpenseLinkedList {

//     private Node head;
//     private Stack<Expense> deletedStack = new Stack<>();

//     // Add Expense
//     public void addExpense(Expense expense) {
//         Node newNode = new Node(expense);

//         if (head == null) {
//             head = newNode;
//             return;
//         }

//         Node temp = head;

//         while (temp.next != null) {
//             temp = temp.next;
//         }

//         temp.next = newNode;
//     }

//     // Display all expenses
//     public ArrayList<Expense> getAllExpenses() {

//         ArrayList<Expense> list = new ArrayList<>();

//         Node temp = head;

//         while (temp != null) {
//             list.add(temp.expense);
//             temp = temp.next;
//         }

//         return list;
//     }

//     // Search by ID
//     public Expense searchExpense(int id) {

//         Node temp = head;

//         while (temp != null) {

//             if (temp.expense.getId() == id) {
//                 return temp.expense;
//             }

//             temp = temp.next;
//         }

//         return null;
//     }

//     // Search by Category
//     public ArrayList<Expense> searchByCategory(String category) {

//         ArrayList<Expense> result = new ArrayList<>();

//         Node temp = head;

//         while (temp != null) {

//             if (temp.expense.getCategory().equalsIgnoreCase(category)) {
//                 result.add(temp.expense);
//             }

//             temp = temp.next;
//         }

//         return result;
//     }

//     // Delete Expense
//     public boolean deleteExpense(int id) {

//         if (head == null)
//             return false;

//         // Delete first node
//         if (head.expense.getId() == id) {

//             deletedStack.push(head.expense);

//             head = head.next;

//             return true;
//         }

//         Node current = head;
//         Node previous = null;

//         while (current != null) {

//             if (current.expense.getId() == id) {

//                 deletedStack.push(current.expense);

//                 previous.next = current.next;

//                 return true;
//             }

//             previous = current;
//             current = current.next;
//         }

//         return false;
//     }

//     // Undo Delete
//     public boolean undoDelete() {

//         if (deletedStack.isEmpty())
//             return false;

//         Expense expense = deletedStack.pop();

//         addExpense(expense);

//         return true;
//     }

//     // Calculate Total Expense
//     public double getTotalExpense() {

//         double total = 0;

//         Node temp = head;

//         while (temp != null) {

//             total += temp.expense.getAmount();

//             temp = temp.next;
//         }

//         return total;
//     }

//     // Check duplicate ID
//     public boolean idExists(int id) {

//         return searchExpense(id) != null;
//     }

//     // Clear all data
//     public void clear() {

//         head = null;

//         deletedStack.clear();
//     }

// }
import java.util.ArrayList;
import java.util.Stack;

public class ExpenseLinkedList {

    private Node head;
    private Stack<Expense> deletedStack = new Stack<>();

    // Add Expense
    public void addExpense(Expense expense) {

        Node newNode = new Node(expense);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Display all expenses
    public ArrayList<Expense> getAllExpenses() {

        ArrayList<Expense> list = new ArrayList<>();

        Node temp = head;

        while (temp != null) {

            list.add(temp.expense);
            temp = temp.next;
        }

        return list;
    }

    // Search by ID
    public Expense searchExpense(int id) {

        Node temp = head;

        while (temp != null) {

            if (temp.expense.getId() == id) {
                return temp.expense;
            }

            temp = temp.next;
        }

        return null;
    }

    // Search by Category
    public ArrayList<Expense> searchByCategory(String category) {

        ArrayList<Expense> result = new ArrayList<>();

        Node temp = head;

        while (temp != null) {

            if (temp.expense.getCategory().equalsIgnoreCase(category)) {
                result.add(temp.expense);
            }

            temp = temp.next;
        }

        return result;
    }

    // Delete Expense
    public boolean deleteExpense(int id) {

        if (head == null)
            return false;

        // Delete first node
        if (head.expense.getId() == id) {

            deletedStack.push(head.expense);

            head = head.next;

            return true;
        }

        Node current = head;
        Node previous = null;

        while (current != null) {

            if (current.expense.getId() == id) {

                deletedStack.push(current.expense);

                previous.next = current.next;

                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Undo Delete
    public boolean undoDelete() {

        if (deletedStack.isEmpty())
            return false;

        Expense expense = deletedStack.pop();

        addExpense(expense);

        return true;
    }

    // Calculate Total Expense
    public double getTotalExpense() {

        double total = 0;

        Node temp = head;

        while (temp != null) {

            total += temp.expense.getAmount();

            temp = temp.next;
        }

        return total;
    }

    // Check duplicate ID
    public boolean idExists(int id) {

        return searchExpense(id) != null;
    }

    // Clear all data
    public void clear() {

        head = null;

        deletedStack.clear();
    }
}