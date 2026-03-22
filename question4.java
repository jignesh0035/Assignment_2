public class question4 {
    static abstract class Employee
    {
    String empName;
    double basicSlry;
    abstract void calculateSlry();
    }
    static class FullTimeEmployee extends Employee
    {
        FullTimeEmployee(String empName, double basicSlry)
        {
            this.empName = empName;
            this.basicSlry = basicSlry;
        }

        @Override
        void calculateSlry()
        {
            // Implementation for full-time employee salary calculation
            if(basicSlry >= 30000)
            {
                basicSlry += 5000;
            }
            else{
                basicSlry += 2000;
            }
            System.out.println("Employee Name: " + empName + "\nSalary: " + basicSlry);
        }
    }
    static class PartTimeEmployee extends Employee
    {
        int hrsWorked;
        double hrsRate;
        double salary = 0.0;
        PartTimeEmployee(String empName /*double basicSlry*/, int hrsWorked, double hrsRate)
        {
            this.empName = empName;
            //this.basicSlry = basicSlry;
            this.hrsWorked = hrsWorked;
            this.hrsRate = hrsRate;
        }

        @Override
        void calculateSlry()
        {
            // Implementation for full-time employee salary calculation
            salary = hrsRate * hrsWorked;
            System.out.println("Employee Name: " + empName + "\nSalary: " + salary);
        }
    }

    public static void main(String[] args) {
        PartTimeEmployee p1 = new PartTimeEmployee("Bhavesh", 200, 7.8);
        p1.calculateSlry();
    }

    
}
