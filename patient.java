public class patient {
    protected String patientID;
    protected String patientName;
    protected String gender;
    protected String bloodGroup;
    protected String disease;
    protected String admitDate;
    protected String roomNo;
    protected String doctorID;
    protected String doctorName;
    protected String dischargeDate;

    public patient(String patientID,String patientName,String gender,String bloodGroup,String disease,String admitDate,String roomNo,String doctorID, String doctorName,String dischargeDate){
       this.patientID = patientID;
       this.patientName = patientName;
       this.gender = gender;
       this.bloodGroup = bloodGroup;
       this.disease = disease;
       this.admitDate = admitDate;
       this.roomNo = roomNo;
       this.doctorID = doctorID;
       this.doctorName = doctorName;
       this.dischargeDate = dischargeDate;


    }
    public String getPatientID(){
        return patientID;
    }
    public String getPatientName(){
        return patientName;
    }
    public String getGender(){
        return gender;
    }
    public String getBloodGroup(){
        return bloodGroup;
    }
    public String getDisease(){
        return disease;
    }
    public String getAdmitDate(){
        return  admitDate;
    }
    public String getRoomNo(){
        return roomNo;
    }
    public String getDoctorID() {
        return doctorID;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getDischargeDate(){
        return  dischargeDate;
    }
    public void setPatientID(String patientID){
        this.patientID = patientID;
    }
    public void setPatientName(String patientName){
        this.patientName = patientName;
    }
    public void setGender(String gender){
        this.gender = gender;
    }
    public void setBloodGroup(String bloodGroup){
        this.bloodGroup = bloodGroup;
    }
    public void setDisease(String disease){
        this.disease = disease;
    }
    public void setAdmitDate(String admitDate){
        this.admitDate = admitDate;
    }
    public void setRoomNo(String roomNo){
        this.roomNo = roomNo;
    }
    public void setDoctorID(String doctorID){
        this.doctorID = doctorID;
    }
    public void setDoctorName(String doctorName){
        this.doctorName = doctorName;
    }
    public void setDischargeDate(String dischargeDate){
        this.dischargeDate = dischargeDate;
    }

    @Override
    public String toString() {
        return "Name='" + patientName + "getroomNo=" + roomNo + ", Contact=";
    }
}
