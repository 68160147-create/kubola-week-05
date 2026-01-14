import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;


public class Lab05_06 {


    public static void main(String[] args) {


        JFrame frame = new JFrame("Save File with JFileChooser");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        // เมนูหลัก
        JMenu menuFlie = new JMenu("Flie");
        // เมนูย่อย
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemExit = new JMenuItem("Quit");
        // เพิ่มเมนูย่อย
        menuFlie.add(itemSave);
        menuFlie.addSeparator();
        menuFlie.add(itemExit);
        // เพิ่มเมนูหลักเข้า MenuBar
        menuBar.add(menuFlie);
        // ตั้งค่า MenuBar ให้ Frame
        frame.setJMenuBar(menuBar);

        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);


        itemSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(frame);


                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();


                    try {
                        PrintWriter writer = new PrintWriter(file);
                        writer.write(textArea.getText());
                        writer.close();


                        JOptionPane.showMessageDialog(frame,
                                "Save file successfully.");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame,
                                "Error. Unable to save file.");
                    }
                }
            }
        });
        itemExit.addActionListener(e -> {
            System.exit(0);
        });


        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);


        frame.setVisible(true);
    }
}
