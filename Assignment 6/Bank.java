/*Define a checked exception called InsufficientFundsException that represents an
insufficient balance scenario in a banking application. Develop a simple banking program
that utilizes this exception when withdrawing money from an account, and handle it
appropriately.*/

// InsufficientFundsException.java
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);  // send the message to Exception class
    }
}

// BankAccount.java
public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("✅ Deposited: " + amount);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            // throw our custom exception
            throw new InsufficientFundsException("❌ Not enough balance to withdraw " + amount);
        } else {
            balance -= amount;
            System.out.println("💸 Withdrawn: " + amount);
        }
    }

    public void checkBalance() {
        System.out.println("👤 " + owner + "'s Balance: Rs " + balance);
    }
}

// Main.java
public class Bank {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Shree", 5000); // You rich 💰

        acc.checkBalance();

        try {
            acc.withdraw(2000);  // this should work
            acc.withdraw(4000);  // this should fail and throw
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());  // custom error message
        }

        acc.checkBalance();
    }
}
