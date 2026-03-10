import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {

            System.out.println("\nExpense Management System");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Show Total");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Expense name: ");
                    String name = sc.nextLine();

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    manager.addExpense(new Expense(name, amount, category));

                    break;

                case 2:

                    manager.viewExpenses();

                    break;

                case 3:

                    manager.viewExpenses();

                    System.out.print("Enter expense number to delete: ");

                    int index = sc.nextInt();

                    manager.deleteExpense(index);

                    break;

                case 4:

                    manager.showTotal();

                    break;

                case 5:

                    System.exit(0);

                default:

                    System.out.println("Invalid option.");
            }
        }
    }
}
