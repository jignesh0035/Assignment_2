public class question5 {
    static class Vehicle
    {
        String vehicleName;
        double rentPerDay;

        Vehicle(String vehicleName, double rentPerDay)
        {
            this.vehicleName = vehicleName;
            this.rentPerDay = rentPerDay;
        }

        //void showVehicleDetails();

    }
    static class Car extends Vehicle{
        int days;
        double totalRent = 0.0;

        Car(String vehicleName, double rentPerDay, int days)
        {
            super(vehicleName,rentPerDay);
            this.days = days;
            totalRent = days * rentPerDay;
        }
        void showCar()
        {
            if(days >= 7)
            {
                totalRent = totalRent - (totalRent * 0.15);
            }
            else{
                System.out.println("To get the discount, days must be more than 7");
            }
            System.out.println("Vehicle name: " + vehicleName + "\nRent Per Day: " + rentPerDay + "\nTotal Rent: " + totalRent);
        }

    }
    static class Bike extends Vehicle{
        int days;
        double totalRent = 0.0;

        Bike(String vehicleName, double rentPerDay, int days)
        {
            super(vehicleName,rentPerDay);
            this.days = days;
            totalRent = days * rentPerDay;
        }
        void showBike()
        {
            if(days >= 7)
            {
                totalRent = totalRent - (totalRent * 0.15);
            }
            else{
                System.out.println("To get the discount, days must be more than 7");
            }
            System.out.println("Vehicle name: " + vehicleName + "\nRent Per Day: " + rentPerDay + "\nTotal Rent: " + totalRent);
        }

    }
    public static void main(String args[])
    {
        Car c1 = new Car("Swift", 550, 12);
        c1.showCar();
        Bike b1 = new Bike("Splendor", 340, 3);
        b1.showBike();  
    }
}
