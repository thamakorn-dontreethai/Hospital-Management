import javax.swing.*;


public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        JFrame frame = new JFrame("Hospital Management");
        frame.setSize(1400, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);  // ใช้ Layout แบบกำหนดตำแหน่งเอง

        // สร้าง Panel ของ PatientInfo, ButtonPanel, PaymentDetails และ tablePatient
        PatientInfo patientInfo = new PatientInfo();
        PaymentDetails paymentDetails = new PaymentDetails();
        tablePatient tablepatient = new tablePatient();
        ButtonPanel buttonPanel = new ButtonPanel(patientInfo,paymentDetails,tablepatient); // ส่ง tablePatient ไปยัง ButtonPanel

        // ตั้งตำแหน่ง Panel ให้ไม่ทับกัน
        patientInfo.getPatientPanel().setBounds(10, 10, 400, 350); // ปรับขนาดให้พอดี
        buttonPanel.getButtonContainer().setBounds(650, 50, 100, 250); // วางด้านขวาของ PatientInfo
        paymentDetails.getPaymentPanel().setBounds(10, 380, 850, 200);
        tablepatient.getDataTable().setBounds(900, 20, 400, 550);

        // เพิ่ม Panel ลงใน Frame
        frame.add(patientInfo.getPatientPanel());
        frame.add(buttonPanel.getButtonContainer());
        frame.add(paymentDetails.getPaymentPanel());
        frame.add(tablepatient.getDataTable());

        frame.setVisible(true);
    }

}