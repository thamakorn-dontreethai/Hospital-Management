public class Payment {
    private String RoomCharges;
    private String NoDays;
    private String totalRoomCharges;
    private String service;
    private String billingDate;
    private String paymentMode;
    private String paymentDetails;
    private String totalCharges;
    private String billNo;

    // 🔥 Constructor
    public Payment(String RoomCharges, String NoDays, String totalRoomCharges,
                   String service, String billingDate, String paymentMode,
                   String paymentDetails, String totalCharges, String billNo) {
        this.RoomCharges = RoomCharges;
        this.NoDays = NoDays;
        this.totalRoomCharges = totalRoomCharges;
        this.service = service;
        this.billingDate = billingDate;
        this.paymentMode = paymentMode;
        this.paymentDetails = paymentDetails;
        this.totalCharges = totalCharges;
        this.billNo = billNo;
    }

    public String getRoomCharges() {
        return RoomCharges;
    }

    public void setRoomCharges(String RoomCharges) {
        this.RoomCharges = RoomCharges;
    }

    public String getNoDays() {
        return NoDays;
    }

    public void setNoDays(String NoDays) {
        this.NoDays = NoDays;
    }

    public String getTotalRoomCharges() {
        return totalRoomCharges;
    }

    public void setTotalRoomCharges(String totalRoomCharges) {
        this.totalRoomCharges = totalRoomCharges;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getBillingDate() {
        return billingDate;
    }

    public void setBillingDate(String billingDate) {
        this.billingDate = billingDate;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getPaymentDetails() {
        return paymentDetails;
    }

    public void setPaymentDetails(String paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public String getTotalCharges() {
        return totalCharges;
    }

    public void setTotalCharges(String totalCharges) {
        this.totalCharges = totalCharges;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }
}
