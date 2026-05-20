import java.util.ArrayList;
import java.util.List;
public class User {
    private int userId;
    private String fullName;
    private double balance;
    private List<Purchase> purchases;
    public User() {
        this.purchases = new ArrayList<>();
    }
    public User(int userId, String fullName, double balance) {
        this.userId = userId;
        this.fullName = fullName;
        this.balance = balance;
        this.purchases = new ArrayList<>();
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public List<Purchase> getPurchases() {
        return purchases;
    }
    public void setPurchases(List<Purchase> purchases) {
        this.purchases = purchases;
    }
    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    public boolean withdrawMoney(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void addPurchase(Purchase purchase) {
        purchases.add(purchase);
    }

    @Override
    public String toString() {
        return "Користувач: " + fullName +
                ", баланс: " + balance + " грн";
    }
}