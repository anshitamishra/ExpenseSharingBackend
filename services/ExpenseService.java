package services;

import java.util.Map;
import models.Balance;
import models.Expense;
import models.User;

public class ExpenseService {

    private Balance balance;

    public ExpenseService(Balance balance) {
        this.balance = balance;
    }

   // This method was kept intentionally simple so the balance logic
// is easy to follow and explain during interviews.

    public void addExpense(Expense expense) {

        for (Map.Entry<User, Double> entry : expense.splitDetails.entrySet()) {
            User user = entry.getKey();
            double share = entry.getValue();

            if (!user.userId.equals(expense.paidBy.userId)) {
                balance.addBalance(user, expense.paidBy, share);
            }
        }
    }
}
