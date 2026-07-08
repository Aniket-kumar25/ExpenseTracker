public class Node {
    Expense expense;
    Node next;

    public Node(Expense expense) {
        this.expense = expense;
        this.next = null;
    }
}