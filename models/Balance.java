package models;

import java.util.HashMap;
import java.util.Map;

public class Balance {

    public Map<User, Map<User, Double>> balances = new HashMap<>();

    public void addBalance(User from, User to, double amount) {
        balances.putIfAbsent(from, new HashMap<>());
        balances.get(from).put(
                to,
                balances.get(from).getOrDefault(to, 0.0) + amount
        );
    }
}
