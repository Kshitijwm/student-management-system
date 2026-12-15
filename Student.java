public class Student {
  private int studentId;
    private String studentName;
    private int age;
    private String course;

//Constructor
   public Student(int id, String name, int age, String course){
       this.studentId = id;
        this.studentName = name;
        this.age = age;
        this.course = course;
    }

    //Getter methods
    public int getStudentId() {
        return studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public int getAge() {
        return age;
    }
    public String getCourse() {
        return course;
    }

    //Setter methods
    public void setName(String name)
    {
        this.studentName = name;


    }
    public void setCourse(String course)
    {
        this.course = course;
    }

    
}
