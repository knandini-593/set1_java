class Student {
    private int studentId;
    private String studentName;
    private double marks;

    Student(int id, String name, double marks) {
        this.studentId = id;
        this.studentName = name;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int id) {
        this.studentId = id;
    }

    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String name) {
        this.studentName = name;
    }

    public double getMarks() {
        return marks;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s = new Student(101, "Ravi", 85.5);
        s.displayDetails();
    }
}