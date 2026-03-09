import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class tablePatient extends JPanel {
    final JTable table;
    final DefaultTableModel model;
    final JPanel dataTable;
    final String filePath = "patient_data.txt"; // กำหนดไฟล์เก็บข้อมูล

    public tablePatient() {
        setLayout(new BorderLayout()); // ใช้ Layout แบบ BorderLayout

        // สร้างโมเดลตาราง
        model = new DefaultTableModel();
        model.addColumn("Patient ID");
        model.addColumn("Patient Name");
        model.addColumn("Total Charges");

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Panel สำหรับเก็บตาราง
        dataTable = new JPanel(new BorderLayout());
        dataTable.add(scrollPane, BorderLayout.CENTER);

        add(dataTable, BorderLayout.CENTER);

        loadDataFromFile(); // โหลดข้อมูลจากไฟล์
    }

    // เมธอดเพิ่มข้อมูลผู้ป่วยลงในตาราง
    public void addPatient(String patientID, String patientName, String totalCharges) {
        model.addRow(new Object[]{patientID, patientName, totalCharges});
    }

    // เมธอดโหลดข้อมูลจากไฟล์ (อ่านข้อมูลแบบ Key-Value)
    private void loadDataFromFile() {
        model.setRowCount(0); // ล้างข้อมูลก่อนโหลดใหม่
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            String patientID = "", patientName = "", totalCharges = "";

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Patient ID: ")) {
                    patientID = line.substring(12).trim();
                } else if (line.startsWith("Name: ")) {
                    patientName = line.substring(6).trim();
                } else if (line.startsWith("Total Charges: ")) {
                    totalCharges = line.substring(15).trim();
                    // เพิ่มข้อมูลลงในตาราง
                    model.addRow(new Object[]{patientID, patientName, totalCharges});
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found, creating new file...");
            createNewFile(); // สร้างไฟล์ใหม่ถ้าไม่มี
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    // เมธอดบันทึกข้อมูลลงไฟล์ในรูปแบบ Key-Value

    // ถ้าไม่มีไฟล์ให้สร้างไฟล์ใหม่
    private void createNewFile() {
        try {
            File file = new File(filePath);
            if (file.createNewFile()) {
                System.out.println("Created new data file: " + filePath);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error creating file: " + e.getMessage());
        }
    }
    // เมธอดอัปเดตตาราง (โหลดข้อมูลใหม่จากไฟล์)
    public void updateTable() {
        model.setRowCount(0); // ล้างข้อมูลเก่าก่อน
        loadDataFromFile();   // โหลดข้อมูลใหม่จากไฟล์
    }


    public JPanel getDataTable() {
        return dataTable;
    }
}
