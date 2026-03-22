import java.util.*;
public class question2 {

    static class Student
    {
        String studentName;
        int rollNo;
        int marks;

        Student(String studentName, int rollNo, int marks)
        {
            this.studentName = studentName;
            this.rollNo = rollNo;
            this.marks = marks;
        }

        void showStudent()
        {
            System.out.println("Student Name: "+ studentName + "\nRoll no: " + rollNo + "Marks: " + marks);
        }

    }

    static class Result extends Student
    {
        String grade;

        Result(String studentName, int rollNo, int marks)
        {
            super(studentName, rollNo, marks);
        }

        void calulateGrade()
        {
            if(marks >= 75 && marks < 60) 
            {
                grade = "Distinction";
            }
            else if(marks >= 60 && marks < 50)
            {
                grade = "First Class";
            }
            else if(marks >= 50)
            {
                grade = "Second Class";
            }
            else
            {
                grade = "Fail";
            }
        }
        void showResult()
        {
            System.out.println("Name: " + studentName + "\nRoll no: " + rollNo + "\nMarks: " + marks + "\nGrade: " + grade);
        }


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your name: ");
            String name = sc.nextLine();
            System.out.println("Enter your Roll number: ");
            int rollNo = sc.nextInt();
            System.out.println("Enter your marks: ");
            int marks = sc.nextInt();
            sc.close();

            Result r1 = new Result(name, rollNo, marks);
            r1.calulateGrade();
            r1.showResult();

        }
    }
    
}
