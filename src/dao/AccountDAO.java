package dao;

import model.Account;
import java.util.List;

public interface AccountDAO {

    // 1️⃣ Add new account
    void addAccount(Account account);

    // 2️⃣ View all accounts
    List<Account> getAllAccounts();

    // 3️⃣ Deposit money
    void deposit(int accountNo, double amount);

    // 4️⃣ Withdraw money
    void withdraw(int accountNo, double amount);

    // 5️⃣ Update account holder's name
    void updateAccountName(int accountNo, String newName);

    // 6️⃣ Delete account
    void deleteAccount(int accountNo);
}
