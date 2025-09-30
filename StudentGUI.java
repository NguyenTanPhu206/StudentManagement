package Student_Management;

import static java.awt.AWTEventMulticaster.add;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class StudentGUI extends JFrame implements ActionListener {

    // 1. Khai báo components và Manager
    private StudentManager manager = new StudentManager();
    private JTextArea logArea;
    private JTextField txtID, txtName, txtClass, txtGPA;
    private JButton btnAdd, btnRemove, btnDisplay, btnFind, btnCalculate;

    // Định nghĩa các hằng số màu sắc
    private final Color PRIMARY_COLOR = new Color(38, 117, 186); // Xanh Dương Sâu
    private final Color ACCENT_COLOR = new Color(200, 50, 50); // Đỏ Cảnh báo (cho nút Xóa)
    private final Color BACKGROUND_COLOR = new Color(245, 245, 245); // Xám Rất Nhạt
    private final Color TEXT_COLOR = Color.WHITE;

    public StudentGUI() {
        // --- Thiết lập JFrame ---
        setTitle("HỆ THỐNG QUẢN LÝ SINH VIÊN - DTU");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BACKGROUND_COLOR); // Thiết lập màu nền chung

        // --- 2. Khu vực Log/Hiển thị (CENTER) ---
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        logArea.setForeground(Color.BLACK); // Màu chữ đen

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(PRIMARY_COLOR), // Viền màu xanh
                "KẾT QUẢ VÀ DANH SÁCH SINH VIÊN",
                0, 0, // Vị trí
                new Font("Arial", Font.BOLD, 14),
                PRIMARY_COLOR)); // Tiêu đề màu xanh

        add(scrollPane, BorderLayout.CENTER);

        // --- 3. Khu vực Nhập liệu và Nút (SOUTH) ---
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBackground(BACKGROUND_COLOR);

        // --- Input Fields (SOUTH - WEST) ---
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBackground(Color.WHITE); // Nền trắng cho khu vực nhập
        inputPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "THÔNG TIN SINH VIÊN",
                0, 0,
                new Font("Arial", Font.BOLD, 12),
                PRIMARY_COLOR));

        // Đặt font cho Label
        Font labelFont = new Font("Arial", Font.PLAIN, 13);

        txtID = new JTextField(15);
        txtName = new JTextField(15);
        txtClass = new JTextField(15);
        txtGPA = new JTextField(15);

        // Thêm Labels và TextFields
        JLabel lblID = new JLabel("Mã SV (ID):");
        lblID.setFont(labelFont);
        JLabel lblName = new JLabel("Họ Tên:");
        lblName.setFont(labelFont);
        JLabel lblClass = new JLabel("Lớp:");
        lblClass.setFont(labelFont);
        JLabel lblGPA = new JLabel("ĐTB (GPA):");
        lblGPA.setFont(labelFont);

        inputPanel.add(lblID);
        inputPanel.add(txtID);
        inputPanel.add(lblName);
        inputPanel.add(txtName);
        inputPanel.add(lblClass);
        inputPanel.add(txtClass);
        inputPanel.add(lblGPA);
        inputPanel.add(txtGPA);

        bottomPanel.add(inputPanel, BorderLayout.WEST);

        // --- Buttons (SOUTH - CENTER) ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        buttonPanel.setBackground(BACKGROUND_COLOR);

        // Thiết lập Font và Màu cho Nút
        Font buttonFont = new Font("Arial", Font.BOLD, 12);

        btnAdd = createStyledButton("Thêm SV", buttonFont, PRIMARY_COLOR, TEXT_COLOR);
        btnRemove = createStyledButton("Xóa SV", buttonFont, ACCENT_COLOR, TEXT_COLOR);
        btnDisplay = createStyledButton("Hiển Thị", buttonFont, PRIMARY_COLOR, TEXT_COLOR);
        btnFind = createStyledButton("Tìm SV", buttonFont, PRIMARY_COLOR, TEXT_COLOR);
        btnCalculate = createStyledButton("Tính ĐTB Lớp", buttonFont, new Color(50, 150, 80), TEXT_COLOR); // Màu xanh lá cho tính toán

        // Gán Command
        btnAdd.setActionCommand("ADD");
        btnRemove.setActionCommand("REMOVE");
        btnDisplay.setActionCommand("DISPLAY");
        btnFind.setActionCommand("FIND");
        btnCalculate.setActionCommand("CALCULATE");

        // Đăng ký Listener
        btnAdd.addActionListener(this);
        btnRemove.addActionListener(this);
        btnDisplay.addActionListener(this);
        btnFind.addActionListener(this);
        btnCalculate.addActionListener(this);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);
        buttonPanel.add(btnDisplay);
        buttonPanel.add(btnFind);
        buttonPanel.add(btnCalculate);

        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Phương thức tiện ích để tạo nút bấm có phong cách
    private JButton createStyledButton(String text, Font font, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setBackground(background);
        button.setForeground(foreground);
        // Loại bỏ Border mặc định của Swing và thay bằng LineBorder nhẹ
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false); // Loại bỏ viền focus
        return button;
    }

    // 4. Xử lý Sự kiện (Action Listener) - Giữ nguyên logic cũ
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        logArea.setText("");

        switch (command) {
            case "ADD":
                handleStudentAdd();
                break;
            case "REMOVE":
                handleStudentRemove();
                break;
            case "DISPLAY":
                handleStudentDisplay();
                break;
            case "FIND":
                handleStudentFind();
                break;
            case "CALCULATE":
                handleCalculateGPA();
                break;
        }
    }

    // --- Các Phương thức xử lý chức năng (Giữ nguyên) ---
    private void handleStudentAdd() {
        try {
            String id = txtID.getText().trim();
            String name = txtName.getText().trim();
            String className = txtClass.getText().trim();
            double gpa = Double.parseDouble(txtGPA.getText().trim());

            if (id.isEmpty() || name.isEmpty() || className.isEmpty()) {
                logArea.append("Lỗi: Vui lòng điền đủ Mã SV, Tên và Lớp.\n");
                return;
            }

            Student newStudent = new Student(id, name, className, gpa);
            if (manager.addStudent(newStudent)) {
                logArea.append("Thành công: Đã thêm sinh viên " + id + ".\n");
            } else {
                logArea.append("Lỗi: Mã SV " + id + " đã tồn tại trong hệ thống.\n");
            }

            // Xóa nội dung các ô nhập sau khi thêm
            txtID.setText("");
            txtName.setText("");
            txtClass.setText("");
            txtGPA.setText("");

        } catch (NumberFormatException ex) {
            logArea.append("Lỗi: ĐTB phải là số hợp lệ (ví dụ: 3.25).\n");
        }
    }

    private void handleStudentRemove() {
        String id = txtID.getText().trim();
        if (manager.removeStudent(id)) {
            logArea.append("Thành công: Đã xóa sinh viên có Mã SV: " + id + ".\n");
            txtID.setText("");
        } else {
            logArea.append("Lỗi: Không tìm thấy sinh viên có Mã SV: " + id + ".\n");
        }
    }

    private void handleStudentDisplay() {
        logArea.append("--- DANH SÁCH SINH VIÊN HIỆN CÓ ---\n");
        ArrayList<Student> list = manager.getAllStudents();
        if (list.isEmpty()) {
            logArea.append("Danh sách hiện đang trống.\n");
            return;
        }
        for (Student s : list) {
            logArea.append(s.toString() + "\n");
        }
        logArea.append("----------------------------------\n");
        logArea.append("Tổng số sinh viên: " + list.size() + "\n");
    }

    private void handleStudentFind() {
        String id = txtID.getText().trim();
        if (id.isEmpty()) {
            logArea.append("Vui lòng nhập Mã SV vào ô Mã SV để tìm kiếm.\n");
            return;
        }
        Student s = manager.findStudent(id);

        if (s != null) {
            logArea.append("Tìm thấy sinh viên:\n" + s.toString() + "\n");
            txtName.setText(s.getFullName());
            txtClass.setText(s.getClassName());
            txtGPA.setText(String.valueOf(s.getGpa()));
        } else {
            logArea.append("Không tìm thấy sinh viên có Mã SV: " + id + ".\n");
        }
    }

    private void handleCalculateGPA() {
        String className = JOptionPane.showInputDialog(this,
                "Nhập tên lớp để tính ĐTB (Ví dụ: K10SE):",
                "Tính Điểm Trung Bình Lớp",
                JOptionPane.PLAIN_MESSAGE);

        if (className != null && !className.trim().isEmpty()) {
            double avgGpa = manager.calculateClassAverageGPA(className.trim());
            if (avgGpa > 0) {
                logArea.append(String.format("Điểm ĐTB của lớp %s là: %.2f\n", className.toUpperCase(), avgGpa));
            } else {
                logArea.append("Không tìm thấy sinh viên nào trong lớp: " + className + ".\n");
            }
        }
    }
}
