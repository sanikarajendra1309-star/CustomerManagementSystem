
import java.time.LocalDate;

enum CustomerType {
    REGULAR, SILVER, GOLD, PLATINUM
}

enum PaymentMode {
    CASH, UPI, CARD, CREDIT
}

public class Customer {

    private int customerId;
    private String customerName;
    private String email;
    private String mobileNo;
    private String city;
    private LocalDate registrationDate;
    private CustomerType customerType;

    private double totalPurchase;
    private double creditLimit;
    private double outstandingAmount;

    private int loyaltyPoints;
    private boolean active;

    // Constructor
    public Customer(int customerId, String customerName,
                    String email, String mobileNo, String city,
                    LocalDate registrationDate,
                    CustomerType customerType, double creditLimit) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.mobileNo = mobileNo;
        this.city = city;
        this.registrationDate = registrationDate;
        this.customerType = customerType;
        this.creditLimit = creditLimit;

        this.totalPurchase = 0;
        this.outstandingAmount = 0;
        this.loyaltyPoints = 0;
        this.active = true;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public String getCity() {
        return city;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public double getTotalPurchase() {
        return totalPurchase;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public double getOutstandingAmount() {
        return outstandingAmount;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public boolean isActive() {
        return active;
    }

    // Setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    public void setTotalPurchase(double totalPurchase) {
        this.totalPurchase = totalPurchase;
    }

    public void setCreditLimit(double creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setOutstandingAmount(double outstandingAmount) {
        this.outstandingAmount = outstandingAmount;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Display customer details
    @Override
    public String toString() {
        return "\nCustomer ID: " + customerId
                + "\nName: " + customerName
                + "\nEmail: " + email
                + "\nMobile: " + mobileNo
                + "\nCity: " + city
                + "\nRegistration Date: " + registrationDate
                + "\nCategory: " + customerType
                + "\nTotal Purchase: Rs. " + totalPurchase
                + "\nCredit Limit: Rs. " + creditLimit
                + "\nOutstanding: Rs. " + outstandingAmount
                + "\nLoyalty Points: " + loyaltyPoints
                + "\nActive: " + active;
    }
}
