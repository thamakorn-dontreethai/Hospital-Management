import java.awt.Dimension;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.*;

class ButtonPanel extends JPanel {
    protected JPanel buttonContainer;
    protected JButton btnSave, btnNew, btnDelete, btnUpdate, btnGetData;
    protected PatientInfo patientInfo;
    protected PaymentDetails paymentDetails;
    protected tablePatient tablePatient; // เพิ่ม tablePatient
    protected String selectedID; // To track the selected patient ID

    public ButtonPanel(PatientInfo patientInfo, PaymentDetails paymentDetails, tablePatient tablePatient) {
        this.patientInfo = patientInfo;
        this.paymentDetails = paymentDetails;
        this.tablePatient = tablePatient; // กำหนด tablePatient

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        buttonContainer = new JPanel();
        buttonContainer.setLayout(new BoxLayout(buttonContainer, BoxLayout.Y_AXIS));
        buttonContainer.setPreferredSize(new Dimension(150, 200));

        btnNew = new JButton("New");
        btnSave = new JButton("Save");
        btnDelete = new JButton("Delete");
        btnUpdate = new JButton("Update");
        btnGetData = new JButton("GetData");


        Dimension buttonSize = new Dimension(120, 20);
        btnNew.setPreferredSize(buttonSize);
        btnSave.setPreferredSize(buttonSize);
        btnDelete.setPreferredSize(buttonSize);
        btnUpdate.setPreferredSize(buttonSize);
        btnGetData.setPreferredSize(buttonSize);;

        buttonContainer.add(Box.createVerticalStrut(10));
        buttonContainer.add(btnNew);
        buttonContainer.add(Box.createVerticalStrut(10));
        buttonContainer.add(btnSave);
        buttonContainer.add(Box.createVerticalStrut(10));
        buttonContainer.add(btnDelete);
        buttonContainer.add(Box.createVerticalStrut(10));
        buttonContainer.add(btnUpdate);
        buttonContainer.add(Box.createVerticalStrut(10));
        buttonContainer.add(btnGetData);

        // Disable Delete and Update buttons initially
        btnDelete.setEnabled(false);
        btnUpdate.setEnabled(false);

        // Action Listeners
        btnNew.addActionListener(e -> createNewPatientData());
        btnSave.addActionListener(e -> saveDataAndOpenNotepad());
        btnDelete.addActionListener(e -> deletePatientData());
        btnUpdate.addActionListener(e -> updatePatientData());
        btnGetData.addActionListener(e -> getPatientData());

        add(buttonContainer);
    }

    private void createNewPatientData() {
        patientInfo.clearFields();
        PaymentDetails.clearFields();

        // Disable Delete and Update buttons
        btnDelete.setEnabled(false);
        btnUpdate.setEnabled(false);

        JOptionPane.showMessageDialog(this, "New patient data form created!");
    }

    private void saveDataAndOpenNotepad() {
        String filePath = "patient_data.txt";
        String patientID = patientInfo.getTxtPatientID().trim();

        // ตรวจสอบว่า ID ว่างหรือไม่
        if (patientID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Patient ID cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ตรวจสอบว่า ID ซ้ำหรือไม่
        if (isPatientIDExists(patientID)) {
            JOptionPane.showMessageDialog(null, "Patient ID already exists in the database.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write("Patient ID: " + patientID + "\n");
            writer.write("Name: " + patientInfo.getTxtPatientName() + "\n");
            writer.write("Gender: " + patientInfo.getTxtPatientGender() + "\n");
            writer.write("Blood Group: " + patientInfo.getTxtPatientBloodGroup() + "\n");
            writer.write("Disease: " + patientInfo.getTxtPatientDisease() + "\n");
            writer.write("Admit Date: " + patientInfo.getTxtPatientAdmitDate() + "\n");
            writer.write("Room No.: " + patientInfo.getTxtPatientRoomNo() + "\n");
            writer.write("Doctor ID: " + patientInfo.getTxtPatientDoctorID() + "\n");
            writer.write("Doctor Name: " + patientInfo.getTxtPatientDoctorName() + "\n");
            writer.write("Discharge Date: " + patientInfo.getTxtPatientDischargeDate() + "\n");
            writer.write("Room Charges: " + paymentDetails.getTxtRoomCharges() + "\n");
            writer.write("Total Room Charges: " + paymentDetails.getTxtTotalRoomCharges() + "\n");
            writer.write("No. of Days: " + paymentDetails.getTxtNoDays() + "\n");
            writer.write("Service Charges: " + paymentDetails.getTxtServiceCharges() + "\n");
            writer.write("Billing Date: " + paymentDetails.getTxtBillingDate() + "\n");
            writer.write("Payment Mode: " + paymentDetails.getComboBox().getSelectedItem().toString() + "\n");
            writer.write("Total Charges: " + paymentDetails.getTxtTotalCharges() + "\n");
            writer.write("Bill No.: " + paymentDetails.getTxtBillNo() + "\n");
            writer.write("-----\n");

            JOptionPane.showMessageDialog(null, "Data Saved Successfully");

            tablePatient.addPatient(
                    patientID,
                    patientInfo.getTxtPatientName(),
                    paymentDetails.getTxtTotalCharges()
            );

            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                Runtime.getRuntime().exec("notepad " + filePath);
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error Saving Data: " + ex.getMessage());
        }
    }

    private boolean isPatientIDExists(String patientID) {
        String filePath = "patient_data.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Patient ID: ")) {
                    String existingID = line.substring(12).trim();
                    if (existingID.equals(patientID)) {
                        return true;
                    }
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error reading patient data: " + ex.getMessage());
        }
        return false;
    }


    private void deletePatientData() {
        if (selectedID == null) {
            JOptionPane.showMessageDialog(null, "Please select a patient first using GetData.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this patient?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String filePath = "patient_data.txt";
        String tempFilePath = "temp_patient_data.txt";
        File tempFile = new File(tempFilePath);
        boolean patientFound = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            boolean isTargetPatient = false;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Patient ID: ")) {
                    isTargetPatient = line.equals("Patient ID: " + selectedID);
                    if (isTargetPatient) {
                        patientFound = true;
                        continue; // ข้ามการเขียนข้อมูลของผู้ป่วยที่ต้องการลบ
                    }
                }

                if (!isTargetPatient) {
                    writer.write(line + "\n");
                }
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error deleting patient data: " + ex.getMessage());
            return;
        }

        if (patientFound) {
            File oldFile = new File(filePath);
            oldFile.delete();
            tempFile.renameTo(oldFile);

            // ล้างข้อมูลในฟอร์ม
            patientInfo.clearFields();
            paymentDetails.clearFields();

            // อัปเดตตาราง
            tablePatient.updateTable();

            // ปิดปุ่ม Delete และ Update หลังจากลบข้อมูลแล้ว
            btnDelete.setEnabled(false);
            btnUpdate.setEnabled(false);
            selectedID = null;

            JOptionPane.showMessageDialog(null, "Patient data deleted successfully!");
        } else {
            tempFile.delete();
            JOptionPane.showMessageDialog(null, "Patient ID not found.");
        }
    }
    private void updatePatientData() {
        if (selectedID == null) {
            JOptionPane.showMessageDialog(null, "Please select a patient to update.");
            return;
        }

        String filePath = "patient_data.txt";
        String tempFilePath = "temp_patient_data.txt";
        File tempFile = new File(tempFilePath);
        boolean patientFound = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            boolean isTargetPatient = false;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Patient ID: ")) {
                    isTargetPatient = line.equals("Patient ID: " + selectedID);
                }

                if (isTargetPatient) {
                    if (!patientFound) {
                        // Write updated patient data
                        writer.write("Patient ID: " + patientInfo.getTxtPatientID() + "\n");
                        writer.write("Name: " + patientInfo.getTxtPatientName() + "\n");
                        writer.write("Gender: " + patientInfo.getTxtPatientGender() + "\n");
                        writer.write("Blood Group: " + patientInfo.getTxtPatientBloodGroup() + "\n");
                        writer.write("Disease: " + patientInfo.getTxtPatientDisease() + "\n");
                        writer.write("Admit Date: " + patientInfo.getTxtPatientAdmitDate() + "\n");
                        writer.write("Room No.: " + patientInfo.getTxtPatientRoomNo() + "\n");
                        writer.write("Doctor ID: " + patientInfo.getTxtPatientDoctorID() + "\n");
                        writer.write("Doctor Name: " + patientInfo.getTxtPatientDoctorName() + "\n");
                        writer.write("Discharge Date: " + patientInfo.getTxtPatientDischargeDate() + "\n");

                        // Write updated payment details
                        writer.write("Room Charges: " + paymentDetails.getTxtRoomCharges() + "\n");
                        writer.write("Total Room Charges: " + paymentDetails.getTxtTotalRoomCharges() + "\n");
                        writer.write("No. of Days: " + paymentDetails.getTxtNoDays() + "\n");
                        writer.write("Service Charges: " + paymentDetails.getTxtServiceCharges() + "\n");
                        writer.write("Billing Date: " + paymentDetails.getTxtBillingDate() + "\n");
                        writer.write("Payment Mode: " + paymentDetails.getComboBox().getSelectedItem().toString() + "\n");
                        writer.write("Total Charges: " + paymentDetails.getTxtTotalCharges() + "\n");
                        writer.write("Bill No.: " + paymentDetails.getTxtBillNo() + "\n");
                        writer.write("-----\n");

                        patientFound = true;
                    }
                    continue;
                }

                writer.write(line + "\n");
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error updating patient data: " + ex.getMessage());
            return;
        }

        if (patientFound) {
            File oldFile = new File(filePath);
            oldFile.delete();
            tempFile.renameTo(oldFile);

            // อัปเดตตาราง
            tablePatient.updateTable();

            JOptionPane.showMessageDialog(null, "Patient data updated successfully!");
        } else {
            tempFile.delete();
            JOptionPane.showMessageDialog(null, "Patient ID not found.");
        }
    }
    private void getPatientData() {
        String filePath = "patient_data.txt";
        Map<String, List<String>> patientData = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            List<String> currentPatient = new ArrayList<>();
            String currentID = null;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Patient ID: ")) {
                    if (currentID != null) {
                        patientData.put(currentID, new ArrayList<>(currentPatient));
                        currentPatient.clear();
                    }
                    currentID = line.substring(11).trim();
                }
                currentPatient.add(line);
            }

            if (currentID != null) {
                patientData.put(currentID, new ArrayList<>(currentPatient));
            }

            if (patientData.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No patient records found.");
                return;
            }

            selectedID = (String) JOptionPane.showInputDialog(
                    null, "Select a Patient ID:", "Search Patient",
                    JOptionPane.QUESTION_MESSAGE, null,
                    patientData.keySet().toArray(),
                    patientData.keySet().iterator().next()
            );

            if (selectedID != null) {
                patientInfo.clearFields();
                paymentDetails.clearFields();

                List<String> selectedPatientData = patientData.get(selectedID);
                if (selectedPatientData != null) {
                    for (String detail : selectedPatientData) {
                        if (detail.startsWith("Patient ID: ")) {
                            patientInfo.setTxtPatientID(detail.substring(12).trim());
                        } else if (detail.startsWith("Name: ")) {
                            patientInfo.setTxtPatientName(detail.substring(6).trim());
                        } else if (detail.startsWith("Gender: ")) {
                            patientInfo.setTxtPatientGender(detail.substring(8).trim());
                        } else if (detail.startsWith("Blood Group: ")) {
                            patientInfo.setTxtPatientBloodGroup(detail.substring(13).trim());
                        } else if (detail.startsWith("Disease: ")) {
                            patientInfo.setTxtPatientDisease(detail.substring(9).trim());
                        } else if (detail.startsWith("Admit Date: ")) {
                            patientInfo.setTxtPatientAdmitDate(detail.substring(12).trim());
                        } else if (detail.startsWith("Room No.: ")) {
                            patientInfo.setTxtPatientRoomNo(detail.substring(10).trim());
                        } else if (detail.startsWith("Doctor ID: ")) {
                            patientInfo.setTxtPatientDoctorID(detail.substring(11).trim());
                        } else if (detail.startsWith("Doctor Name: ")) {
                            patientInfo.setTxtPatientDoctorName(detail.substring(13).trim());
                        } else if (detail.startsWith("Discharge Date: ")) {
                            patientInfo.setTxtPatientDischargeDate(detail.substring(16).trim());
                        } else if (detail.startsWith("Room Charges: ")) {
                            paymentDetails.setTxtRoomCharges(detail.substring(14).trim());
                        } else if (detail.startsWith("Total Room Charges: ")) {
                            paymentDetails.setTxtTotalRoomCharges(detail.substring(19).trim());
                        } else if (detail.startsWith("No. of Days: ")) {
                            paymentDetails.setTxtNoDays(detail.substring(13).trim());
                        } else if (detail.startsWith("Service Charges: ")) {
                            paymentDetails.setTxtServiceCharges(detail.substring(17).trim());
                        } else if (detail.startsWith("Billing Date: ")) {
                            paymentDetails.setTxtBillingDate(detail.substring(14).trim());
                        } else if (detail.startsWith("Payment Mode: ")) {
                            paymentDetails.setComboBox(detail.substring(14).trim());
                        } else if (detail.startsWith("Total Charges: ")) {
                            paymentDetails.setTxtTotalCharges(detail.substring(15).trim());
                        } else if (detail.startsWith("Bill No.: ")) {
                            paymentDetails.setTxtBillNo(detail.substring(10).trim());
                        }
                    }

                    // Enable Delete and Update buttons
                    btnDelete.setEnabled(true);
                    btnUpdate.setEnabled(true);

                    // แสดงข้อมูลผู้ป่วยที่ค้นพบในตาราง

                } else {
                    JOptionPane.showMessageDialog(null, "Patient data not found.");
                }
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error reading patient data: " + ex.getMessage());
        }
    }

    public JPanel getButtonContainer() {
        return buttonContainer;
    }
}