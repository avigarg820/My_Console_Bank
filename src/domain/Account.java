package domain;

public class Account {
    private String accountNumber;
    private String account_Holder_Name;
    private String customerId;
    private String accountType;
    private double balance;
// SOme of  the above will be used in openAccount swtich statement

    public Account(String accountNumber, String account_Holder_Name, String customerId, String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.account_Holder_Name = account_Holder_Name;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccount_Holder_Name() {
        return account_Holder_Name;
    }

    public void setAccount_Holder_Name(String account_Holder_Name) {
        this.account_Holder_Name = account_Holder_Name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
