public class question6 {
    static class Account{
        int accountNumber;
        double balance;

        Account(int accountNumber, double balance)
        {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        void showAccount()
        {
            System.out.println("Account Number: " + accountNumber + "\nBalance: " + balance);
        }
    }
    static class Transaction extends Account{
        double withdrawAmnt;
        Transaction(int accountNumber, double balance, double withdrawAmnt)
        {
            super(accountNumber, balance);
            this.withdrawAmnt = withdrawAmnt;
        }
        void withdraw()
        {
            super.showAccount();
            if(withdrawAmnt >= balance)
            {
                System.out.println("You don't have enough balance to withdraw money");
            }
            else{
                balance -= withdrawAmnt;
            }
        }
    }
    public static void main(String args[])
    {
        Transaction a1 = new Transaction(606304824, 14000,20000);
        a1.withdraw();
    }
}
