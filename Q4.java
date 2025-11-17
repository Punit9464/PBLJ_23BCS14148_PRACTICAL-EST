class Student {
    private String name;
    private int rollNo;
    private double marks;
    public String getName() {
        return this.name;
    }
    public int getRollNo() {
        return this.rollNo;
    }
    public double getMarks() {
        return this.marks;
    }
    public void setMarks(double marks) {
        this.marks = marks;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
}

public class Q4 {
    public static void main(String[] args) {
        Student st = new Student();
        st.setName("Punit");
        st.setMarks(99.89);
        st.setRollNo(28);
        System.out.println("Name: " + st.getName() + " Roll No: " + st.getRollNo() + " Marks: " + st.getMarks());
    }
}
