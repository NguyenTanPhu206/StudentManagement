package Student_Management;

import Student_Management.Student;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.io.*;

public class StudentManager {

    private static final String DATA_FILE = "student_data.dat";
    private ArrayList<Student> studentList;

    public StudentManager() {
        // Tải dữ liệu khi khởi tạo
        this.studentList = loadData();
        // Nếu file không tồn tại, khởi tạo dữ liệu mẫu
        if (studentList.isEmpty()) {
            studentList.add(new Student("SE001", "Nguyen Van A", "K10SE", 3.5));
            studentList.add(new Student("SE002", "Tran Thi B", "K11MIS", 3.2));
        }
    }

    // --- LOGIC CƠ BẢN ---
    // 1. Thêm Sinh viên
    public boolean addStudent(Student s) {
        if (findStudent(s.getStudentID()) != null) {
            return false; // ID đã tồn tại
        }
        studentList.add(s);
        saveData(); // Lưu lại ngay sau khi thêm
        return true;
    }

    // 2. Xóa Sinh viên
    public boolean removeStudent(String id) {
        boolean removed = studentList.removeIf(s -> s.getStudentID().equalsIgnoreCase(id));
        if (removed) {
            saveData();
        }
        return removed;
    }

    // 3. Tìm Sinh viên
    public Student findStudent(String id) {
        for (Student s : studentList) {
            if (s.getStudentID().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    // 4. Tính ĐTB Lớp
    public double calculateClassAverageGPA(String className) {
        double totalGpa = 0;
        int count = 0;
        for (Student s : studentList) {
            if (s.getClassName().trim().equalsIgnoreCase(className.trim())) {
                totalGpa += s.getGpa();
                count++;
            }
        }
        return count > 0 ? totalGpa / count : 0.0;
    }

    // 5. Lấy Danh sách
    public ArrayList<Student> getAllStudents() {
        return studentList;
    }

    // --- XỬ LÝ FILE (Sử dụng Object Serialization) ---
    // Lưu dữ liệu vào file
    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(studentList);
        } catch (IOException e) {
            System.err.println("Lỗi khi lưu dữ liệu: " + e.getMessage());
        }
    }

    // Tải dữ liệu từ file
    private ArrayList<Student> loadData() {
        File file = new File(DATA_FILE);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (ArrayList<Student>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Lỗi khi tải dữ liệu. Bắt đầu với danh sách trống.");
            }
        }
        return new ArrayList<>();
    }
}
