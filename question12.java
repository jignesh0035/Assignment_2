public class question12 {
    static class Product
    {
        String productNames[];
        double price[];
        int size;

        Product(int size)
        {
            this.size = size;
            productNames = new String[size];
            price = new double[size];
        }

        void acceptDetails(String[] pname, double[] pvalues)
        {
            for(int i = 0; i<size; i++)
            {
                productNames[i] = pname[i];
                price[i] = pvalues[i];
            }
        }
        void costlyProduct()
        {
            double temp = price[0];
            String mtString = productNames[0];
            for(int i = 1; i<size; i++)
            {
                if(price[i] > temp)
                {
                    temp = price[i];
                    mtString = productNames[i];
                }
            }
            System.out.println("Costly Product is: " + mtString + " With price " + temp);
        }
        void displayProduct()
        {
            for(int i = 0; i<size; i++)
            {
                System.out.println(productNames[i] + ": " + price[i]);
            }
            costlyProduct();
        }
    }
    public static void main(String[] args) {
        Product p1 = new Product(5);
        p1.acceptDetails(new String[]{"T-shirts","TV","Smart-Phone","Laptop","Shirts"},new double[]{230,45000,23499,212199,23344});
        p1.displayProduct();
    }
}
