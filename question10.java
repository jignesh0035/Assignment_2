public class question10 {
    static class Shopping
    {

        void calculateBill(int qty,int price)
        {
            price = price * qty;
            System.out.println("Price: " + price);
        }

        void calculateBill(int price, int qty, double discount)
        {
            double totalAmnt = 0.0;
            totalAmnt = price * qty;
            if(qty >= 10)
            {
                totalAmnt -= (totalAmnt * discount);
            }
            System.out.println("Price: " + totalAmnt);
        }
        void calculateBill(double price)
        {
            System.out.println("Price: " + price);
        }

    }
    public static void main(String[] args) {
        Shopping s1 = new Shopping();
        s1.calculateBill(4,200);
        s1.calculateBill(578.09);
        s1.calculateBill(340,12,0.1);
    }
}
