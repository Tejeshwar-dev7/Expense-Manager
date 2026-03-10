import java.io.*;
import java.util.*;

public class ExpenseManager {

    private static final String FILE_PATH = "data/expenses.txt";

static {
    try {
        File file = new File(FILE_PATH);
        file.getParentFile().mkdirs();
        file.createNewFile();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public void addExpense(Expense expense) throws IOException {

        FileWriter fw = new FileWriter(FILE_PATH, true);
        fw.write(expense.toFileString() + "\n");
        fw.close();

        System.out.println("Expense added successfully.");
    }

    public List<Expense> getAllExpenses() throws IOException {

        List<Expense> list = new ArrayList<>();

        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return list;
        }

        BufferedReader br = new BufferedReader(new FileReader(file));

        String line;

        while ((line = br.readLine()) != null) {
            list.add(Expense.fromFileString(line));
        }

        br.close();

        return list;
    }

    public void viewExpenses() throws IOException {

        List<Expense> expenses = getAllExpenses();

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        int i = 1;

        for (Expense e : expenses) {

            System.out.println(i + ". "
                    + e.getName() + " | "
                    + e.getCategory() + " | "
                    + e.getAmount());

            i++;
        }
    }

    public void showTotal() throws IOException {

        List<Expense> expenses = getAllExpenses();

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.println("Total Expense: " + total);
    }

    public void deleteExpense(int index) throws IOException {

        List<Expense> expenses = getAllExpenses();

        if (index < 1 || index > expenses.size()) {
            System.out.println("Invalid index.");
            return;
        }

        expenses.remove(index - 1);

        FileWriter fw = new FileWriter(FILE_PATH);

        for (Expense e : expenses) {
            fw.write(e.toFileString() + "\n");
        }

        fw.close();

        System.out.println("Expense deleted.");
    }
}