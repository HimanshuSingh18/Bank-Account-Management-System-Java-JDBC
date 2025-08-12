package main;

import dao.AccountDAO;
import dao.AccountDAOImpl;
import model.Account;

import java.util.List;

public class App {
    public static void main(String[] args) {
        AccountDAO dao = new AccountDAOImpl();

        // 1️⃣ Add new account
        // dao.addAccount(new Account(1009, "Isha", 9500.0));

        // 2️⃣ View all accounts
         List<Account> accounts = dao.getAllAccounts();
        
        // 3️⃣ Deposit
        //dao.deposit(1002, 1000);
         
                        // for 3rd operation write 2nd operation line
                        // 2️⃣ View all accounts
                        // List<Account> accounts = dao.getAllAccounts();
         
        
        // 4️⃣ Withdraw
        //dao.withdraw(1003, 500);
                        // 2️⃣ View all accounts
                        //List<Account> accounts = dao.getAllAccounts();
           
        
        // 5️⃣ Update name
        // dao.updateAccountName(1001, "Anil Sharma");
                        // 2️⃣ View all accounts
                        //List<Account> accounts = dao.getAllAccounts();
        
        // 6️⃣ Delete account
        // dao.deleteAccount(1008);
                        // 2️⃣ View all accounts
                        //List<Account> accounts = dao.getAllAccounts();
        
        for (Account acc : accounts) {
            System.out.println(acc);
        }

    }
}
