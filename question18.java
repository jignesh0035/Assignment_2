public class question18 {
    interface EmployeeDetails {
        void displayEmployeeDetails();
    }
    interface SalaryCalculations
    {
        double calculateHRA();
        double calculateDA();
        double calculateGrossSalary();
    }

    static class Employee implements EmployeeDetails,SalaryCalculations
    {
        String employeeName;
        int empId;
        double baseSalary;

        Employee(String employeeName, int empId, double baseSalary)
        {
            this.employeeName = employeeName;
            this.empId = empId;
            this.baseSalary = baseSalary;
        }

        @Override
        public void displayEmployeeDetails() {
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Employee ID: " + empId);
            System.out.println("Base Salary: " + baseSalary);
            System.out.println("Total Salary: " + calculateGrossSalary());
        }

        @Override
        public double calculateHRA() {
            return baseSalary * 0.20;
        }

        @Override
        public double calculateDA() {
            return baseSalary * 0.10;
        }

        @Override
        public double calculateGrossSalary() {
            return baseSalary + calculateHRA() + calculateDA();
        }
    }

    static class Manager extends Employee{
        double bonusAmount;
        Manager(String employeeName, int empId, double baseSalary, double bonusAmount)
        {
            super(employeeName, empId, baseSalary);
            this.bonusAmount = bonusAmount;
        }

        @Override
        public double calculateGrossSalary()
        {
            return baseSalary + bonusAmount;
        }
        @Override
        public void displayEmployeeDetails()
        {
            System.out.println("Employee Id: " + empId);
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Base Salary: " + baseSalary);
            System.out.println("Total Salary: " + calculateGrossSalary());
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Jignesh", 2101, 21000);
        e1.displayEmployeeDetails();
        Manager m1 = new Manager("Shubham", 2100, 23000, 2000);
        m1.displayEmployeeDetails();
    }
}
