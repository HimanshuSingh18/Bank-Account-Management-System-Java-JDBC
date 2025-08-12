package dao;

import model.Account;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAOImpl implements AccountDAO {

    // 1️⃣ Add new account
    @Override
    public void addAccount(Account acc) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO accounts VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, acc.getAccountNo());
            ps.setString(2, acc.getName());
            ps.setDouble(3, acc.getBalance());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ View all accounts
    @Override
    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM accounts";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                int accNo = rs.getInt("account_no");
                String name = rs.getString("name");
                double balance = rs.getDouble("balance");
                list.add(new Account(accNo, name, balance));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3️⃣ Deposit money
    @Override
    public void deposit(int accountNo, double amount) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accountNo);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4️⃣ Withdraw money
    @Override
    public void withdraw(int accountNo, double amount) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE accounts SET balance = balance - ? WHERE account_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, accountNo);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5️⃣ Update account holder's name
    @Override
    public void updateAccountName(int accountNo, String newName) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE accounts SET name = ? WHERE account_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newName);
            ps.setInt(2, accountNo);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6️⃣ Delete account
    @Override
    public void deleteAccount(int accountNo) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM accounts WHERE account_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, accountNo);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
