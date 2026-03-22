public class question19 {
    public interface PaymentGateway {
        public void processPayment();
    }
    public interface OrderDetails
    {
        public void showDetails();
    }

    public static class OnlineOrder implements PaymentGateway,OrderDetails
    {
        private int orderId;
        private String customerName;
        private double amount;

        OnlineOrder(int orderId, String customerName, double amount)
        {
            this.orderId = orderId;
            this.customerName = customerName;
            this.amount = amount;
        }
        public void processPayment()
        {
            if (amount <= 0) {
                System.out.println("Invalid Payment Amount");
            }
            else if(amount >= 5000)
            {
                amount = amount - (amount * 0.5);
                System.out.println("You got discount of 5% " + amount + " discounted amount");
            }
            else
            {
                System.out.println("Payment successfully");
            }
        }
        public void showDetails()
        {
            System.out.println("Order ID: " + orderId);
            System.out.println("Customer Name: " + customerName);
            System.out.println("Amount: " + amount);
        }
        public void confirmDetails()
        {
            showDetails();
            processPayment();
        }
    }

    public static void main(String[] args) {
        OnlineOrder o1 = new OnlineOrder(2100, "Shubham", 5000);
        o1.confirmDetails();
    }
}
