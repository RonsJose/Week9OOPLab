package ie.atu;

public class BankAccount {

    private String accNo;
    private String name;
    private double balance;

    //Constructor
    public BankAccount(String accNo, String name, double balance) {
        if (balance <= 0)
            throw new IllegalArgumentException("Balance must be greater than 0.");
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    //Constructor
    public BankAccount() {

    }

    //Method to get account number
    public String getAccNo() {
        return accNo;
    }

    //Method to get account name
    public String getName() {
        return name;
    }

    //Method to get balance
    public double getBalance() {
        return balance;
    }

    //Method to deposit money
    public double deposit(int amount) {
        if (amount <= 0)//Checks to see if the amount is equal to or less than 0
            throw new IllegalArgumentException("Deposit must be greater than 0.");//Throws exception if value is less than or equal to 0
        balance += amount; //Increases balance by amount
        return balance ;
    }

    //method to withdraw money
    public double withdraw(int i) {
        if (i <= 0)//Checks to see if the amount is equal to or less than 0
            throw new IllegalArgumentException("Withdrawal must be greater than 0.");//Throws exception if value is less than or equal to 0
        if (i > balance)//Checks to see if withdraw amount is more than balance
            throw new IllegalArgumentException("Withdrawal must be less than or equal to balance.");//Throws exception
        balance -= i; //Decreases balance by amount
        return balance ;
    }
}
