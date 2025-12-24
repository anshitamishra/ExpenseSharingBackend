import java.util.HashMap;
import java.util.Map;

import models.Balance;
import models.Expense;
import models.Group;
import models.User;
import enums.SplitType;
import services.ExpenseService;

public class Main {

    public static void main(String[] args) {

        // Creating users
        User anshita = new User("U1", "Anshita", "anshita@gmail.com");
        User rahul = new User("U2", "Rahul", "rahul@gmail.com");
        User neha = new User("U3", "Neha", "neha@gmail.com");

        // Creating a group
        Group tripGroup = new Group("G1", "Goa Trip");
        tripGroup.users.add(anshita);
        tripGroup.users.add(rahul);
        tripGroup.users.add(neha);

        // Initializing balance and service
        Balance balance = new Balance();
        ExpenseService expenseService = new ExpenseService(balance);

        // Creating an equal split expense
        Map<User, Double> splitDetails = new HashMap<>();
        splitDetails.put(anshita, 100.0);
        splitDetails.put(rahul, 100.0);
        splitDetails.put(neha, 100.0);

        Expense dinnerExpense = new Expense(
                "E1",
                300,
                anshita,
                SplitType.EQUAL,
                splitDetails
        );

        // Adding expense
        expenseService.addExpense(dinnerExpense);

        System.out.println("Expense added successfully for Goa Trip.");
    }
}
