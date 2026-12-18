import banking.BankAccount;

public class Main {
    public static void main(String[] args){
        BankAccount account = new BankAccount("WX-1924678");

        IO.println(account.getAccountNumber());

        //мы не можем изменить accountNumber, так как после инициализации мы не можем изменить поле объявленное как final
        //account.accountNumber="Why isn't it possible?It's just not. Why not, you stupid bastard?";
    }
}
