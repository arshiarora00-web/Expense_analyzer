import java.time.YearMonth;
import java.util.Map;
import java.util.TreeMap;

public class MonthlyYearlyReports {
    public static void showMonthlyReport() {
        System.out.print("Enter month (YYYY-MM): ");
        try {
            YearMonth month = YearMonth.parse(Main.sc.nextLine().trim());
            double total = Main.expenses.stream()
                    .filter(e -> YearMonth.from(e.date).equals(month))
                    .mapToDouble(e -> e.amount).sum();
            System.out.println("Monthly Report for " + month + ": Rs. " + total);
        } catch (RuntimeException ex) {
            System.out.println("Invalid month! Use YYYY-MM.");
        }
    }

    public static void showYearlyReport() {
        System.out.print("Enter year (YYYY): ");
        try {
            int year = Integer.parseInt(Main.sc.nextLine().trim());
            Map<Integer, Double> monthlyTotals = new TreeMap<>();
            for (Expense e : Main.expenses) {
                if (e.date.getYear() == year)
                    monthlyTotals.merge(e.date.getMonthValue(), e.amount, Double::sum);
            }
            double total = 0;
            System.out.println("Yearly Report for " + year);
            for (Map.Entry<Integer, Double> entry : monthlyTotals.entrySet()) {
                System.out.printf("Month %02d: Rs. %.2f%n", entry.getKey(), entry.getValue());
                total += entry.getValue();
            }
            System.out.printf("Total yearly spending: Rs. %.2f%n", total);
        } catch (NumberFormatException ex) {
            System.out.println("Invalid year!");
        }
    }
}
