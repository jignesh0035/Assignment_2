public class question9 {
    abstract static class MovieTicket
{
    String movieName;
    String theaterName;
    int numTickets;
    MovieTicket(String movieName, String theaterName, int numTickets)
    {
        this.movieName = movieName;
        this.theaterName = theaterName;
        this.numTickets = numTickets;
    }
    abstract void calculateTotalPrice();
    abstract void confirmBooking();
}
    static class RegularTicket extends MovieTicket
    {
    int price;
    double totalPrice;
    RegularTicket(int price, String movieName, String theaterName, int numTickets)
    {
        super(movieName, theaterName, numTickets);
        this.price = price;
    }
    void calculateTotalPrice()
    {
        if(numTickets <= 0)
        {
            System.out.println("Invalid number of tickets");
        }
        else if(numTickets >= 1 && numTickets <= 15)
        {
           if(numTickets >= 5 && numTickets < 10)
           {
               price *= numTickets;
               totalPrice = price - (price * 0.1);
            }
            else{
                price *= numTickets;
                totalPrice = price - (price * 0.2);
            }
        }
        else
        {
            System.out.println("Ticket number exceed");
        }
    }
    @Override
    void confirmBooking()
    {
        System.out.println("Booking confirmed for " + movieName + " at " + theaterName + " with Regular Ticket");
        System.out.println("Total Price: " + totalPrice);
    }
}
static class PremiumTicket extends MovieTicket
{
    int price;
    double totalPrice;
    PremiumTicket(int price, String movieName, String theaterName, int numTickets)
    {
        super(movieName, theaterName, numTickets);
        this.price = price;
    }
    void calculateTotalPrice()
    {
        if(numTickets <= 0)
        {
            System.out.println("Invalid number of tickets");
        }
        else if(numTickets >= 1 && numTickets <= 15)
        {
           if(numTickets >= 5 && numTickets < 10)
           {
               price *= numTickets;
               totalPrice = price - (price * 0.1);
            }
            else{
                price *= numTickets;
                totalPrice = price - (price * 0.2);
            }
        }
        else
        {
            System.out.println("Ticket number exceed");
        }
    }
    @Override
    void confirmBooking()
    {
        System.out.println("Booking confirmed for " + movieName + " at " + theaterName + " with Premium Ticket");
        System.out.println("Total Price: " + totalPrice);
    }
}
static class VipTicket extends MovieTicket
{
    int price;
    double totalPrice;
    VipTicket(int price, String movieName, String theaterName, int numTickets)
    {
        super(movieName, theaterName, numTickets);
        this.price = price;
    }
    void calculateTotalPrice()
    {
        if(numTickets <= 0)
        {
            System.out.println("Invalid number of tickets");
        }
        else if(numTickets >= 1 && numTickets <= 15)
        {
           if(numTickets >= 5 && numTickets < 10)
           {
               price *= numTickets;
               totalPrice = price - (price * 0.1);
            }
            else{
                price *= numTickets;
                totalPrice = price - (price * 0.2);
            }
        }
        else
        {
            System.out.println("Ticket number exceed");
        }
        if (numTickets >= 8)
        {
            totalPrice = totalPrice - 100;
        }
    }
    @Override
    void confirmBooking()
    {
        System.out.println("Booking confirmed for " + movieName + " at " + theaterName + " with " + numTickets + " VIP Tickets");
        System.out.println("Total Price: " + totalPrice);
    }
}
    public static void main(String args [])
    {
        VipTicket v1 = new VipTicket(400, "Dhurandhar : The Revenge", "Cinepolis Kunkarbag", 10);
        v1.calculateTotalPrice();
        v1.confirmBooking();
    }
}

