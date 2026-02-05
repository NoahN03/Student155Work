package School;

public class Student {

    private String StudentName;
    private int StudentID;
    private static int nextID = 100;


    public Student(String StudentName, int StudentID){
        this.StudentName = StudentName;
        this.StudentID = StudentID;
    }

    public Student(String StudentName){
        this(StudentName, nextID++);
    }

    public boolean precedesById(Student student){
        return this.StudentID < student.StudentID;
    }

    public void changeName(String NewName){
        StudentName = NewName;
    }

    public String studentString(){
        return "Student ID: " + StudentID + " - Name: " + StudentName;
    }

}
