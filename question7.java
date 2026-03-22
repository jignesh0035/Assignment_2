public class question7 {
    abstract static class Order{
        int orderId;
        String productName;
        int qty;
        double price;
        Order(int orderId, String productName, int qty, double price)
        {
            this.orderId = orderId;
            this.productName = productName;
            this.qty = qty;
            this.price = price;
        }
        abstract void displayOrderDetails();
    }
    abstract static class Payment
    {
        double amount;
        Payment(double amount)
        {
            this.amount = amount;
        }
        abstract void processPayment();
    }
    static class creditCardOrder extends Order
    {
        creditCardOrder(int orderId, String productName,int qty,double price)
        {
            super(orderId, productName, qty, price);
        }
        @Override
        void displayOrderDetails()
        {
            System.out.println("Order ID: " + orderId + "\nProduct Name: " + productName + "\nQty: " + qty + "\nPrice: " + price);
        }
    }
    static class payPalOrder extends Order
    {
        payPalOrder(int orderId, String productName,int qty,double price)
        {
            super(orderId, productName, qty, price);
        }
        @Override
        void displayOrderDetails()
        {
            System.out.println("Order ID: " + orderId + "\nProduct Name: " + productName + "\nQty: " + qty + "\nPrice: " + price);
        }
    }
    static class upiOrder extends Order
    {
        upiOrder(int orderId, String productName,int qty,double price)
        {
            super(orderId, productName, qty, price);
        }
        @Override
        void displayOrderDetails()
        {
            System.out.println("Order ID: " + orderId + "\nProduct Name: " + productName + "\nQty: " + qty + "\nPrice: " + price);
        }
    }
    static class creditCardPayment extends Payment
    {
        creditCardPayment(double amount)
        {
            super(amount);
        }

        @Override
        void processPayment()
        {
            System.out.println(amount + " Amount is paid through Credit Card");
        }
    }
    static class payPalPayment extends Payment
    {
        payPalPayment(double amount)
        {
            super(amount);
        }

        @Override
        void processPayment()
        {
            System.out.println(amount + " Amount is paid through Pay Pal");
        }
    }
    static class upiPayment extends Payment
    {
        upiPayment(double amount)
        {
            super(amount);
        }

        @Override
        void processPayment()
        {
            System.out.println(amount + " Amount is paid through UPI");
        }
    }
    public static void main(String[] args) {
        int qty = 2;
        double price = 2500.00;
        creditCardOrder c1 = new creditCardOrder(2100, "Full Sleeve Shirt",qty,price);
        creditCardPayment c2 = new creditCardPayment(qty*price);
        c1.displayOrderDetails();
        c2.processPayment();
    }
}
