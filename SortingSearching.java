import java.util.Comparator;

public class SortingSearching {
    public static void sortByDate() {
        Main.expenses.sort(Comparator.comparing(e -> e.date));
        System.out.println("Expenses sorted by date.");
        Main.viewExpenses();
    }

    public static void sortByAmount() {
        Main.expenses.sort(Comparator.comparingDouble(e -> e.amount));
        System.out.println("Expenses sorted by amount.");
        Main.viewExpenses();
    }

    public static void searchById(int id) {
        for (Expense e : Main.expenses) {
            if (e.id == id) { e.displayExpense(); return; }
        }
        System.out.println("Expense ID not found!");
    }

    public static void searchByCategory(String category) {
        boolean found = false;
        for (Expense e : Main.expenses) {
            if (e.category.equalsIgnoreCase(category.trim())) {
                e.displayExpense(); found = true;
            }
        }
        if (!found) System.out.println("No expenses found in this category.");
    }
}
