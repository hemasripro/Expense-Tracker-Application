import java.util.*;

public class ExpenseTracker {

    static ArrayList<String> expenses = new ArrayList<>();
    static ArrayList<Double> amounts = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Show Total");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter category: ");
                String category = sc.nextLine();

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();

                expenses.add(category);
                amounts.add(amount);

                System.out.println("Expense added!");

            } else if (choice == 2) {
                System.out.println("\nExpenses:");
                for (int i = 0; i < expenses.size(); i++) {
                    System.out.println(expenses.get(i) + " - " + amounts.get(i));
                }

            } else if (choice == 3) {
                double total = 0;
                for (double amt : amounts) {
                    total += amt;
                }
                System.out.println("Total Spending: " + total);

            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}