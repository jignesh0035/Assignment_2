public class question3 {
    static class Account {
        String accountHolderName;
        double balance;

        Account(String accountHolderName, double balance)
        {
            this.accountHolderName = accountHolderName;
            this.balance = balance;
        }
        void showDetails()
        {
            System.out.println("Account Name: " + accountHolderName + "\nBalance: " + balance);
        }
    }
    static class SavingAccount extends Account
    {
        double interestRate;
        SavingAccount(String accounHolderName, double balance, double interestRate)
        {
            super(accounHolderName, balance);
            this.interestRate = interestRate;
        }
        void calculateInterest()
        {   
            if(balance >= 5000)
            {
                balance = balance + (balance * interestRate);
            }

        }@Override
        void showDetails()
        {
            System.out.println("Account Name: " + accountHolderName + "\nBalance: " + balance);
        }
    }
static class CurrentAccount extends Account
    {
        double withdrawAmnt;
        CurrentAccount(String accountHolderName, double balance, double withdrawAmnt)
        {
            super(accountHolderName, balance);
            this.withdrawAmnt = withdrawAmnt;
        }

        void withdrawMethod()
        {
            if(balance >= withdrawAmnt)
            {
                balance -= withdrawAmnt;
                System.out.println(withdrawAmnt + "rupees withdrawn from your account");
            }
            else{
                System.out.println("You don't have a sufficient balance");
            }
        }
        @Override
        void showDetails()
        {
            System.out.println("Account Name: " + accountHolderName + "\nBalance: " + balance);
        }
    }
    public static void main(String[] args) {
        SavingAccount s1 = new SavingAccount("Shubham", 34000.00, 1.5);
        s1.calculateInterest();
        s1.showDetails();
        
    }
}
