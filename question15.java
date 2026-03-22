import java.util.Scanner;
public class question15 {
    static class Person
    {
        String name;
        int age;
        Person(String name, int age)
        {
            this.name = name;
            this.age = age;
        }
        void showDetails()
        {
            System.out.println("Name: " + name + "\nAge: " + age);
        }
    }
    static class Student extends Person
    {
        int rollNo;
        Student(String name,int age, int rollNo)
        {
            super(name, age);
            this.rollNo = rollNo;
        }
        @Override
        void showDetails()
        {
          System.out.println("Name: " + name + "\nAge: " + age + "\nRoll no: " + rollNo);  
        }
    }
    static class Result extends Student
    {
        int marks;
        String grade;
        Result(String name, int age, int rollNo, int marks)
        {
            super(name, age, rollNo);
            this.marks = marks;
        }
        void calculateGrade()
        {
            if(marks <= 99 && marks > 60)
            {
                grade = "A";
            }else if(marks <= 60 && marks > 40)
            {
                grade = "B";
            }else if(marks < 40)
            {
                grade = "C";
            }
            else
            {
                grade = "Fail";
            }
        }
        @Override
        void showDetails()
        {
         calculateGrade();
         System.out.println("Name: " + name + "\nAge: " + age + "\nRoll no: " + rollNo + "\nMarks: " + marks + "\nGrade: " + grade);   
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
        System.out.println("Enter your age");
        int age = sc.nextInt();
        System.out.println("Enter your Roll no:");
        int rollNo = sc.nextInt();
        System.out.println("Enter your marks");
        int marks = sc.nextInt();
        sc.close();
        Result s1 = new Result(name, age, rollNo,marks);
        s1.showDetails();
    }
}
