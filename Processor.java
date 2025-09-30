package Student_Management;

import javax.swing.SwingUtilities;

public class Processor {
     public static void main(String[] args) {
        // Đảm bảo chạy trong Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new StudentGUI());
    }
}
