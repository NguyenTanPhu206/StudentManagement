package Student_Management;

import java.io.Serializable;

public class Student implements Serializable{
    private static final long serialVersionUID = 1L;
    private String studentID; 
    private String fullName;  
    private String className; 
    private double gpa;       

    public Student(String studentID, String fullName, String className, double gpa) {
        this.studentID = studentID;
        this.fullName = fullName;
        this.className = className;
        this.gpa = gpa;
    }

    // --- Getters ---
    public String getStudentID() { return studentID; }
    public String getFullName() { return fullName; }
    public String getClassName() { return className; }
    public double getGpa() { return gpa; }
    
    // --- Setters (Cần cho chức năng Chỉnh sửa) ---
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setClassName(String className) { this.className = className; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    // Phương thức hiển thị thông tin sinh viên
    @Override
    public String toString() {
        return String.format("Mã SV: %s | Tên: %s | Lớp: %s | ĐTB: %.2f", 
                             studentID, fullName, className, gpa);
    }
}
