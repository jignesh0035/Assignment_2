public class question20 {
    public interface BookDetails {
        public void showBookInfo();
    }
    public interface FineCalculator
    {
        public double calculateFine(int lateDays);
    }
    public static class Library implements BookDetails,FineCalculator
    {
        protected String bookName;
        protected String studentName;
        protected double amount = 0.0;

        Library(String bookName, String studentName)
        {
            this.bookName = bookName;
            this.studentName = studentName;
        }

        public double calculateFine(int lateDays)
        {
            amount = 10 * lateDays;
            if(lateDays > 7)
            {
                amount += 50.00;
            }
            return amount;
        }
        public void showBookInfo()
        {
            System.out.println("Student Name: " + studentName);
            System.out.println("Book Name: " + bookName);
        }
    }
    public static void main(String args[])
    {
        int lateDays = 8;
        Library l1 = new Library("Atomic Habbit", "Dhwanit");
        double result = l1.calculateFine(lateDays);
        l1.showBookInfo();
        System.out.println("Rent for " + lateDays + " Days: " + result);
    }
}
