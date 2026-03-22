public class question22 {
    public interface AccountOperations {
        public void deposit(double amount);
    }
    public interface LoanService {
        public void calculateLoanEligibilty(double salary);
        
    }
    public static class SmartBank implements AccountOperations,LoanService
    {
        protected double balance = 0.0;
        public void deposit(double amount)
        {
            balance += amount;
            System.out.println(amount + " deposited.");
        }
        public void calculateLoanEligibilty(double salary)
        {
            if(salary >=  30000)
                System.out.println("Elligible for the loan");
            else
                System.out.println("Not elligible");
        }
        public void showBalance()
        {
            System.out.println("Balance: " + balance);
        }

    }

    public static void main(String[] args) {
        SmartBank s1 = new SmartBank();
        s1.deposit(23000);
        s1.showBalance();
        s1.calculateLoanEligibilty(20000);
    }

}
