
public class Account {
    private int accountId;
    private String accountHolderName;
    private double balance;
    private String accountType;
    
    public Account(String accountHolderName, double balance, String accountType) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }
    public Account(int accountId,String accountHolderName, double balance, String accountType) {
        this.accountId=accountId;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }
    public int getAccountId() {
        return accountId;
    }
    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    public  void display(){
        System.out.println("Account Details...........");
        System.out.println("Account Id:"+accountId);
        System.out.println("Account Holder Name:"+accountHolderName);
        System.out.println("Account balance:"+balance);
        System.out.println("Account Type:"+accountType);
    }


}
