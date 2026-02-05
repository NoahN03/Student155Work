package School;

public class Course {
    private String CourseName;
    private String CourseDpt;
    private int CourseNum;
    private int CreditHr;


    public Course(String CourseName, String CourseDpt, int CourseNum, int CreditHr){
        this.CourseName = CourseName;
        this.CourseDpt = CourseDpt;
        this.CourseNum = CourseNum;
        this.CreditHr = CreditHr;
    }

    public String CourseString(){
        return "Course Name: " + CourseName + " - Course Department: " + CourseDpt + " - Course Number: " + CourseNum + " - Credit Hours: " + CreditHr;
    }

}
