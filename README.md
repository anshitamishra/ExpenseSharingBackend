# Expense Sharing Backend

This project is a backend design for a simplified expense sharing application inspired by Splitwise.

I focused on implementing the core logic behind expense sharing instead of building a full UI or database. The main goal was to keep the system easy to understand, easy to explain, and close to real-world scenarios such as trips or group expenses.

## Features
- Create users and groups
- Add shared expenses
- Support equal, exact, and percentage splits
- Track who owes whom
- Simplify balances to reduce unnecessary transactions

## Tech Stack
- Java
- In-memory data structures

## Design Approach
I intentionally avoided overengineering the solution. The logic is divided into models and services so that each responsibility is clear. This makes the code readable, maintainable, and easy to extend in the future.
