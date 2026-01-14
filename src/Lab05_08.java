import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Lab05_08 {

    private JFrame frame;
    private JTextArea textArea;
    private JFileChooser fileChooser;
    private File currentFile = null;

    public Lab05_08() {
        // 1. ตั้งค่าหน้าจอ (ใส่ชื่อ-นามสกุล รหัสนิสิต และเลขที่ ตามที่ต้องการ)
        frame = new JFrame("Tinnaphat Juecharoen 68160147 n28");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. สร้าง TextArea และ ScrollPane
        textArea = new JTextArea();
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        // 3. สร้างระบบเมนู
        createMenuBar();

        fileChooser = new JFileChooser();

        frame.setVisible(true);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        // สร้างรายการเมนู (MenuItems)
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exitItem = new JMenuItem("Exit");

        // เพิ่ม ActionListeners ให้แต่ละเมนู
        newItem.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
            frame.setTitle("New File - Simple Editor");
        });

        openItem.addActionListener(e -> openFile());
        saveItem.addActionListener(e -> saveFile(false));
        saveAsItem.addActionListener(e -> saveFile(true));
        exitItem.addActionListener(e -> System.exit(0));

        // นำ MenuItem ใส่ใน Menu
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator(); // เส้นคั่น
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);
    }

    private void openFile() {
        int result = fileChooser.showOpenDialog(frame);
        if (result == JFileChooser.APPROVE_OPTION) {
            currentFile = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(currentFile))) {
                textArea.setText("");
                String line;
                while ((line = reader.readLine()) != null) {
                    textArea.append(line + "\n");
                }
                frame.setTitle(currentFile.getName() + " - Simple Editor");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error opening file", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveFile(boolean saveAs) {
        // ถ้าเป็นการ Save ครั้งแรก หรือกด Save As ให้เปิดหน้าต่างเลือกที่อยู่ไฟล์
        if (saveAs || currentFile == null) {
            int result = fileChooser.showSaveDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                currentFile = fileChooser.getSelectedFile();
            } else {
                return; // ยกเลิกการเซฟ
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(currentFile))) {
            writer.write(textArea.getText());
            frame.setTitle(currentFile.getName() + " - Simple Editor");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving file", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // รันโปรแกรมใน Event Dispatch Thread เพื่อความปลอดภัยของ GUI
        SwingUtilities.invokeLater(() -> new Lab05_08());
    }
}