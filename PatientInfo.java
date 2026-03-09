
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.*;

class PatientInfo {
    JPanel patientPanel;
    JTextField txtPatientID, txtPatientName, txtPatientGender, txtPatientBloodGroup,
            txtPatientDisease, txtPatientAdmitDate, txtPatientRoomNo, txtPatientDoctorID,
            txtPatientDoctorName, txtPatientDischargeDate;

    public PatientInfo() {
        patientPanel = new JPanel();
        patientPanel.setLayout(null);
        patientPanel.setBorder(BorderFactory.createTitledBorder("Patient Info"));

        JLabel lblPatientID = new JLabel("Patient ID:");
        lblPatientID.setBounds(20, 30, 80, 20);
        patientPanel.add(lblPatientID);
        txtPatientID = new JTextField();
        txtPatientID.setBounds(120, 30, 150, 20);
        patientPanel.add(txtPatientID);

        JButton btnSearch = new JButton(">");
        btnSearch.setBounds(275, 30, 45, 20);
        patientPanel.add(btnSearch);

        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchPatient();
            }
        });

        // Adding other labels and text fields
        createLabelsAndFields();
    }

    private void createLabelsAndFields() {
        // Patient Name
        JLabel lblPatientName = new JLabel("Patient Name:");
        lblPatientName.setBounds(20, 60, 100, 20);
        patientPanel.add(lblPatientName);
        txtPatientName = new JTextField();
        txtPatientName.setBounds(120, 60, 180, 20);
        patientPanel.add(txtPatientName);

        // Gender
        JLabel lblPatientGender = new JLabel("Gender:");
        lblPatientGender.setBounds(20, 90, 120, 20);
        patientPanel.add(lblPatientGender);
        txtPatientGender = new JTextField();
        txtPatientGender.setBounds(120, 90, 190, 20);
        patientPanel.add(txtPatientGender);

        // Blood Group
        JLabel lblPatientBloodGroup = new JLabel("Blood Group:");
        lblPatientBloodGroup.setBounds(20, 120, 140, 20);
        patientPanel.add(lblPatientBloodGroup);
        txtPatientBloodGroup = new JTextField();
        txtPatientBloodGroup.setBounds(120, 120, 190, 20);
        patientPanel.add(txtPatientBloodGroup);

        // Disease
        JLabel lblPatientDisease = new JLabel("Disease:");
        lblPatientDisease.setBounds(20, 150, 160, 20);
        patientPanel.add(lblPatientDisease);
        txtPatientDisease = new JTextField();
        txtPatientDisease.setBounds(120, 150, 190, 20);
        patientPanel.add(txtPatientDisease);

        // Admit Date
        JLabel lblPatientAdmitDate = new JLabel("Admit Date:");
        lblPatientAdmitDate.setBounds(20, 180, 180, 20);
        patientPanel.add(lblPatientAdmitDate);
        txtPatientAdmitDate = new JTextField();
        txtPatientAdmitDate.setBounds(120, 180, 90, 20);
        patientPanel.add(txtPatientAdmitDate);
        JLabel lblDateFormatAdmit = new JLabel("(YYYY-MM-DD)");
        lblDateFormatAdmit.setBounds(220, 180, 100, 20);
        patientPanel.add(lblDateFormatAdmit);

        // Room No.
        JLabel lblPatientRoomNo = new JLabel("Room No.:");
        lblPatientRoomNo.setBounds(20, 210, 200, 20);
        patientPanel.add(lblPatientRoomNo);
        txtPatientRoomNo = new JTextField();
        txtPatientRoomNo.setBounds(120, 210, 90, 20);
        patientPanel.add(txtPatientRoomNo);

        // Doctor ID
        JLabel lblPatientDoctorID = new JLabel("Doctor ID:");
        lblPatientDoctorID.setBounds(20, 240, 220, 20);
        patientPanel.add(lblPatientDoctorID);
        txtPatientDoctorID = new JTextField();
        txtPatientDoctorID.setBounds(120, 240, 50, 20);
        patientPanel.add(txtPatientDoctorID);

        // Doctor Name
        JLabel lblPatientDoctorName = new JLabel("Doctor Name:");
        lblPatientDoctorName.setBounds(20, 270, 240, 20);
        patientPanel.add(lblPatientDoctorName);
        txtPatientDoctorName = new JTextField();
        txtPatientDoctorName.setBounds(120, 270, 190, 20);
        patientPanel.add(txtPatientDoctorName);

        // Discharge Date
        JLabel lblPatientDischargeDate = new JLabel("Discharge Date:");
        lblPatientDischargeDate.setBounds(20, 300, 260, 20);
        patientPanel.add(lblPatientDischargeDate);
        txtPatientDischargeDate = new JTextField();
        txtPatientDischargeDate.setBounds(120, 300, 90, 20);
        patientPanel.add(txtPatientDischargeDate);
        JLabel lblDischargeDate = new JLabel("(YYYY-MM-DD)");
        lblDischargeDate.setBounds(220, 300, 100, 20);
        patientPanel.add(lblDischargeDate);
    }

    private void searchPatient() {
        String patientID = txtPatientID.getText().trim();
        if (patientID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter a Patient ID.");
            return;
        }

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

            if (patientData.containsKey(patientID)) {
                // Display patient details if ID is found
                clearFields();
                displayPatientData(patientData.get(patientID));
            } else {
                JOptionPane.showMessageDialog(null, "Patient ID not found.");
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error reading patient data: " + ex.getMessage());
        }
    }

    void clearFields() {
        txtPatientID.setText("");
        txtPatientName.setText("");
        txtPatientGender.setText("");
        txtPatientBloodGroup.setText("");
        txtPatientDisease.setText("");
        txtPatientAdmitDate.setText("");
        txtPatientRoomNo.setText("");
        txtPatientDoctorID.setText("");
        txtPatientDoctorName.setText("");
        txtPatientDischargeDate.setText("");
    }

    private void displayPatientData(List<String> patientDetails) {
        for (String detail : patientDetails) {
            if (detail.startsWith("Patient ID: ")) {
                txtPatientID.setText(detail.substring(12).trim());
            } else if (detail.startsWith("Name: ")) {
                txtPatientName.setText(detail.substring(6).trim());
            } else if (detail.startsWith("Gender: ")) {
                txtPatientGender.setText(detail.substring(8).trim());
            } else if (detail.startsWith("Blood Group: ")) {
                txtPatientBloodGroup.setText(detail.substring(13).trim());
            } else if (detail.startsWith("Disease: ")) {
                txtPatientDisease.setText(detail.substring(9).trim());
            } else if (detail.startsWith("Admit Date: ")) {
                txtPatientAdmitDate.setText(detail.substring(12).trim());
            } else if (detail.startsWith("Room No.: ")) {
                txtPatientRoomNo.setText(detail.substring(10).trim());
            } else if (detail.startsWith("Doctor ID: ")) {
                txtPatientDoctorID.setText(detail.substring(11).trim());
            } else if (detail.startsWith("Doctor Name: ")) {
                txtPatientDoctorName.setText(detail.substring(13).trim());
            } else if (detail.startsWith("Discharge Date: ")) {
                txtPatientDischargeDate.setText(detail.substring(16).trim());
            }
        }
    }
    public ArrayList<String> getPatientData() {
        ArrayList<String> patientData = new ArrayList<>();
        patientData.add(getTxtPatientID());
        patientData.add(getTxtPatientName());
        patientData.add("0"); // Total Charges (สามารถปรับเป็นค่าจริงได้)
        return patientData;
    }

    // Getter methods for patient information
    public String getTxtPatientID() {
        return txtPatientID.getText();
    }

    public String getTxtPatientName() {
        return txtPatientName.getText();
    }

    public String getTxtPatientGender() {
        return txtPatientGender.getText();
    }

    public String getTxtPatientBloodGroup() {
        return txtPatientBloodGroup.getText();
    }

    public String getTxtPatientDisease() {
        return txtPatientDisease.getText();
    }

    public String getTxtPatientAdmitDate() {
        return txtPatientAdmitDate.getText();
    }

    public String getTxtPatientRoomNo() {
        return txtPatientRoomNo.getText();
    }

    public String getTxtPatientDoctorID() {
        return txtPatientDoctorID.getText();
    }

    public String getTxtPatientDoctorName() {
        return txtPatientDoctorName.getText();
    }

    public String getTxtPatientDischargeDate() {
        return txtPatientDischargeDate.getText();
    }

    // Setter methods for patient information
    public void setTxtPatientID(String patientID) {
        txtPatientID.setText(patientID);
    }

    public void setTxtPatientName(String patientName) {
        txtPatientName.setText(patientName);
    }

    public void setTxtPatientGender(String patientGender) {
        txtPatientGender.setText(patientGender);
    }

    public void setTxtPatientBloodGroup(String patientBloodGroup) {
        txtPatientBloodGroup.setText(patientBloodGroup);
    }

    public void setTxtPatientDisease(String patientDisease) {
        txtPatientDisease.setText(patientDisease);
    }

    public void setTxtPatientAdmitDate(String patientAdmitDate) {
        txtPatientAdmitDate.setText(patientAdmitDate);
    }

    public void setTxtPatientRoomNo(String patientRoomNo) {
        txtPatientRoomNo.setText(patientRoomNo);
    }

    public void setTxtPatientDoctorID(String patientDoctorID) {
        txtPatientDoctorID.setText(patientDoctorID);
    }

    public void setTxtPatientDoctorName(String patientDoctorName) {
        txtPatientDoctorName.setText(patientDoctorName);
    }

    public void setTxtPatientDischargeDate(String patientDischargeDate) {
        txtPatientDischargeDate.setText(patientDischargeDate);
    }

    public JPanel getPatientPanel() {
        return patientPanel;
    }
}
