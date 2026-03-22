public class question16 {
    static class University
    {
        static String universityName = "Gujarat University";
    }
    static class UnderGraduate extends University
    {
       int marks;
       UnderGraduate(int marks)
       {
        this.marks = marks;
        System.out.println("University Name: " + universityName);
        checkEligibilty();
       }
       void checkEligibilty()
       {
        if(marks <= 50)
            System.out.println("You are not elligible for Admission");
        else
            System.out.println("You are elligible");
       }
    }
    static class PostGraduate extends University
    {
        int marks;
        PostGraduate(int marks)
        {
            this.marks = marks;
            System.out.println("University Name: " + universityName);
            checkEligibilty();
        }
        void checkEligibilty()
       {
        if(marks <= 50)
            System.out.println("You are not elligible for Admission");
        else
            System.out.println("You are elligible");
       }
    }

    public static void main(String[] args) {
        UnderGraduate u1 = new UnderGraduate(60);
        u1.getClass();
        
    }
}
