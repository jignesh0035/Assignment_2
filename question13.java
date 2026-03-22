public class question13 {
    static class Course
    {
        String[] studentNames;
        String[] courseNames;
        int size;
        Course(int size)
        {
            this.size = size;
            studentNames = new String[size];
            courseNames = new String[size];
        }

        void acceptDetails(String[] sname, String[] cname)
        {
            for(int i = 0; i<size; i++)
            {
                studentNames[i] = sname[i];
                courseNames[i] = cname[i];
            }
            display();
        }
        void countStudentInCourse(String course)
        {
            int count = 0;
            for(int i = 0; i<size; i++)
            {
                if(courseNames[i] == course)
                {
                    count++;
                }
            }
            if(count == 0)
                System.out.println("Please provide appropriate course name");
            System.out.println("There are " + count + " students in " + course + " course.");
        }

        void display()
        {
            for(int i = 0; i<size; i++)
            {
                System.out.println(studentNames[i] + "------->" + courseNames[i]);
            }
        }

    }

    public static void main(String args[])
    {
        Course c1 = new Course(5);
        c1.acceptDetails(new String[]{"Jay","Shubham","Om","Yuvraj","Vansh"},new String[]{"Computer Science","Computer Science","ACCA","B.Com","MBA"});
        c1.countStudentInCourse("Computer Science");
    }
}
