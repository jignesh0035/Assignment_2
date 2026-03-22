public class question21 {
    public interface TheoryMarks {
        public void getTheoryMarks(int marks);
    }
    public interface  PracticalMarks{
        public void getPracitcalMarks(int marks);
    }
    public static class ResultSystem implements TheoryMarks, PracticalMarks
    {
        protected int theory;
        protected int practical;
        public void getTheoryMarks(int marks)
        {
            theory = marks;
        }
        public void getPracitcalMarks(int marks)
        {
            practical = marks;
        }

        public void showResult()
        {
            int total = (theory + practical)/2;
            if(total >= 75)
            {
                System.out.println("Result: Distinction");
            }else if(total >= 50)
            {
                System.out.println("Result: Pass");
            }
            else
            {
                System.out.println("Result: Fail");
            }
        }
    }
    public static void main(String args[])
    {
        ResultSystem r1 = new ResultSystem();
        r1.getTheoryMarks(50);
        r1.getPracitcalMarks(75);
        r1.showResult();

    }
}
