import java.util.Scanner;

class Website
{
    String webName;
    Website(String webName)
    {
        this.webName = webName;
    }

    void showWebsite()
    {
        System.out.println("Website name: "+webName);
    }
}
class Product extends Website{
    String productName;
    double price;

    Product(String webName, String productName, double price) {
        super(webName);
        this.productName = productName;
        this.price = price;
    }

    void showProduct()
    {
        System.out.println("Website name: " + webName + "\nProduct Name: " + productName + "\nPrice: " + price);
    }
}
class Order extends Product{
    int qty;
    double totalAmnt = 0.0;

    Order(String webName, String productName, double price, int qty)
    {
        super(webName, productName, price);
        this.qty = qty;
    }
    void showOrder()
    {
        double totalAmnt = price * qty;
        if(totalAmnt >= 2000)
        {
            System.out.println("You got a free delivery");
        }
        else{
            totalAmnt += 100;
        }
        System.out.println("Website name: " + webName + "\nProduct Name: " + productName + "\nPrice: " + price + "\nTotal Amount: " + totalAmnt);
    }
}
public class question1 {

    public static void main(String args[])
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the website name: ");
    String webName = sc.nextLine();
    System.out.println("Enter a product name: ");
    String productName = sc.nextLine();
    System.out.println("Enter a price: ");
    double price = sc.nextDouble();
    int qty = 3;

    Order o1 = new Order(webName, productName, price, qty);
    o1.showOrder();

    sc.close();
    }


    
}
