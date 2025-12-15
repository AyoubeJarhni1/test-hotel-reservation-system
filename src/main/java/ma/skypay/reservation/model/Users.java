package ma.skypay.reservation.model;

public class Users {

    private final int userId;
    private int balance;

    public Users(int id, int balance) {
        this.userId = id;
        this.balance = balance;
    }

    public int getId() {
        return userId;
    }

    public int getBalance() {
        return balance;
    }
    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void updateBalance(int amount) {
        this.balance -= amount;
    }

    @Override
    public String toString() {
        return "Users{" +
                "userId=" + userId +
                ", balance=" + balance +
                '}';
    }
}

