package models;

import java.util.Map;
import enums.SplitType;

public class Expense {

    public String expenseId;
    public double amount;
    public User paidBy;
    public SplitType splitType;
    public Map<User, Double> splitDetails;

    public Expense(String expenseId,
                   double amount,
                   User paidBy,
                   SplitType splitType,
                   Map<User, Double> splitDetails) {

        this.expenseId = expenseId;
        this.amount = amount;
        this.paidBy = paidBy;
        this.splitType = splitType;
        this.splitDetails = splitDetails;
    }
}
