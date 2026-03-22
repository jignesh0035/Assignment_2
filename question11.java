public class question11 {
    static class Mobile
    {
        static String storeName = "Chaudhary & Chauhan Mobile Shop";

        void calculateBill(int price)
        {
            System.out.println("Shop name: " + storeName + "\nPrice: " + price);
        }

        void calculateBill(int price, int qty)
        {
            double totalAmnt = price * qty;
            if(qty > 10)
            {
                totalAmnt -= (totalAmnt * 0.1);
            }
            System.out.println("Shop Name: " + storeName + "\nPrice: " + totalAmnt);
        }

    }
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.calculateBill(12000,15);
    }
}
