package banking;

public class BankAccount {
    public final String accountNumber;
    public BankAccount(String num){
        this.accountNumber = num;
    }
    public String getAccountNumber() {
        return this.accountNumber;
    }
}
