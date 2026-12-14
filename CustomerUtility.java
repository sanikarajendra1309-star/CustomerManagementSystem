
import java.time.LocalDate;
import java.util.*;

public class CustomerUtility {

    // Store customers using HashMap
    private static HashMap<Integer, Customer> customers =
            new HashMap<>();

    // Custom exceptions
    static class CustomerNotFoundException
            extends RuntimeException {
        CustomerNotFoundException(String message) {
            super(message);
        }
    }

    static class DuplicateCustomerException
            extends RuntimeException {
        DuplicateCustomerException(String message) {
            super(message);
        }
    }

    static class InvalidPurchaseException
            extends RuntimeException {
        InvalidPurchaseException(String message) {
            super(message);
        }
    }

    static class InsufficientCreditException
            extends RuntimeException {
        InsufficientCreditException(String message) {
            super(message);
        }
    }

    static class InvalidPaymentException
            extends RuntimeException {
        InvalidPaymentException(String message) {
            super(message);
        }
    }

    static class InactiveCustomerException
            extends RuntimeException {
        InactiveCustomerException(String message) {
            super(message);
        }
    }

    static class InsufficientLoyaltyPointsException
            extends RuntimeException {
        InsufficientLoyaltyPointsException(String message) {
            super(message);
        }
    }

    // Find customer
    private static Customer findCustomer(int id) {
        Customer customer = customers.get(id);

        if (customer == null) {
            throw new CustomerNotFoundException(
                    "Customer not found!");
        }

        return customer;
    }

    // Validate customer is active
    private static void checkActive(Customer customer) {
        if (!customer.isActive()) {
            throw new InactiveCustomerException(
                    "Customer is inactive!");
        }
    }

    // Module A: Create 10 sample customers
    public static void getCustomers() {

        if (!customers.isEmpty()) {
            return;
        }

        customers.put(101, new Customer(
                101, "Rahul", "rahul@gmail.com",
                "9876543210", "Mumbai",
                LocalDate.now(), CustomerType.REGULAR, 20000));

        customers.put(102, new Customer(
                102, "Priya", "priya@gmail.com",
                "9876543211", "Pune",
                LocalDate.now(), CustomerType.REGULAR, 30000));

        customers.put(103, new Customer(
                103, "Amit", "amit@gmail.com",
                "9876543212", "Vasai",
                LocalDate.now(), CustomerType.SILVER, 25000));

        customers.put(104, new Customer(
                104, "Neha", "neha@gmail.com",
                "9876543213", "Mumbai",
                LocalDate.now(), CustomerType.GOLD, 50000));

        customers.put(105, new Customer(
                105, "Riya", "riya@gmail.com",
                "9876543214", "Pune",
                LocalDate.now(), CustomerType.PLATINUM, 100000));

        customers.put(106, new Customer(
                106, "Karan", "karan@gmail.com",
                "9876543215", "Delhi",
                LocalDate.now(), CustomerType.REGULAR, 15000));

        customers.put(107, new Customer(
                107, "Sneha", "sneha@gmail.com",
                "9876543216", "Mumbai",
                LocalDate.now(), CustomerType.SILVER, 25000));

        customers.put(108, new Customer(
                108, "Arjun", "arjun@gmail.com",
                "9876543217", "Nashik",
                LocalDate.now(), CustomerType.GOLD, 40000));

        customers.put(109, new Customer(
                109, "Pooja", "pooja@gmail.com",
                "9876543218", "Pune",
                LocalDate.now(), CustomerType.REGULAR, 20000));

        customers.put(110, new Customer(
                110, "Vikram", "vikram@gmail.com",
                "9876543219", "Delhi",
                LocalDate.now(), CustomerType.PLATINUM, 100000));

        System.out.println("10 customers loaded successfully!");
    }

    // 1. Display all customers
    public static void showCustomers() {

        System.out.println("\n--- ALL CUSTOMERS ---");

        for (Customer c : customers.values()) {
            System.out.println(c);
            System.out.println("----------------------");
        }

        System.out.println("Total Customers: " + customers.size());
    }

    // 2. Search customer by ID
    public static void showCustomer(int customerId) {
        System.out.println(findCustomer(customerId));
    }

    // 3. Add customer
    public static void addCustomer(Customer customer) {

        if (customers.containsKey(customer.getCustomerId())) {
            throw new DuplicateCustomerException(
                    "Customer ID already exists!");
        }

        if (!customer.getEmail().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email!");
        }

        if (!customer.getMobileNo().matches("\\d{10}")) {
            throw new IllegalArgumentException(
                    "Mobile number must contain 10 digits!");
        }

        if (customer.getCustomerName().isBlank()
                || customer.getCity().isBlank()) {
            throw new IllegalArgumentException(
                    "Name and city cannot be empty!");
        }

        if (customer.getCreditLimit() < 0) {
            throw new IllegalArgumentException(
                    "Credit limit cannot be negative!");
        }

        for (Customer c : customers.values()) {

            if (c.getEmail().equalsIgnoreCase(customer.getEmail())
                    || c.getMobileNo().equals(customer.getMobileNo())) {
                throw new DuplicateCustomerException(
                        "Email or mobile already exists!");
            }
        }

        customers.put(customer.getCustomerId(), customer);

        System.out.println("Customer added successfully!");
    }

    // 4. Update customer
    public static void updateCustomer(int id, String name,
                                      String email, String mobile,
                                      String city) {

        Customer c = findCustomer(id);

        if (name == null || name.isBlank()
                || city == null || city.isBlank()) {
            throw new IllegalArgumentException(
                    "Name and city cannot be empty!");
        }

        if (email == null || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Invalid email!");
        }

        if (mobile == null || !mobile.matches("\\d{10}")) {
            throw new IllegalArgumentException(
                    "Invalid mobile number!");
        }

        for (Customer other : customers.values()) {
            if (other.getCustomerId() != id) {

                if (other.getEmail().equalsIgnoreCase(email)
                        || other.getMobileNo().equals(mobile)) {
                    throw new DuplicateCustomerException(
                            "Email or mobile already exists!");
                }
            }
        }

        c.setCustomerName(name);
        c.setEmail(email);
        c.setMobileNo(mobile);
        c.setCity(city);

        System.out.println("Customer updated successfully!");
    }

    // 5. Calculate discount
    public static double calculateDiscount(int id,
                                           double purchaseAmount) {

        Customer c = findCustomer(id);
        checkActive(c);

        if (purchaseAmount <= 0) {
            throw new InvalidPurchaseException(
                    "Purchase amount must be positive!");
        }

        double rate = switch (c.getCustomerType()) {
            case REGULAR -> 0;
            case SILVER -> 5;
            case GOLD -> 7;
            case PLATINUM -> 10;
        };

        return purchaseAmount * rate / 100;
    }

    // 6. Process purchase
    public static void processPurchase(int id,
                                       double purchaseAmount,
                                       PaymentMode mode) {

        Customer c = findCustomer(id);
        checkActive(c);

        if (purchaseAmount <= 0 || mode == null) {
            throw new InvalidPurchaseException(
                    "Invalid purchase details!");
        }

        // Existing membership discount
        double discount = calculateDiscount(id, purchaseAmount);

        double netAmount = purchaseAmount - discount;

        // Check credit availability
        if (mode == PaymentMode.CREDIT) {

            double availableCredit =
                    c.getCreditLimit() - c.getOutstandingAmount();

            if (netAmount > availableCredit) {
                throw new InsufficientCreditException(
                        "Insufficient credit limit!");
            }

            c.setOutstandingAmount(
                    c.getOutstandingAmount() + netAmount);
        }

        // Update cumulative purchase
        c.setTotalPurchase(
                c.getTotalPurchase() + purchaseAmount);

        // Award loyalty points on net amount
        calculateLoyaltyPoints(id, netAmount);

        // Update customer category after purchase
        updateCustomerCategory(id);

        System.out.println("\nPurchase successful!");
        System.out.println("Purchase Amount: Rs. " + purchaseAmount);
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Final Amount: Rs. " + netAmount);
        System.out.println("Payment Mode: " + mode);
        System.out.println("Total Purchase: Rs. "
                + c.getTotalPurchase());
        System.out.println("Outstanding: Rs. "
                + c.getOutstandingAmount());
        System.out.println("Loyalty Points: "
                + c.getLoyaltyPoints());
        System.out.println("New Category: "
                + c.getCustomerType());
    }

    // 7. Update customer category
    public static void updateCustomerCategory(int id) {

        Customer c = findCustomer(id);
        double total = c.getTotalPurchase();

        if (total >= 100000) {
            c.setCustomerType(CustomerType.PLATINUM);
        } else if (total >= 50000) {
            c.setCustomerType(CustomerType.GOLD);
        } else if (total >= 20000) {
            c.setCustomerType(CustomerType.SILVER);
        } else {
            c.setCustomerType(CustomerType.REGULAR);
        }
    }

    // 8. Calculate loyalty points
    public static void calculateLoyaltyPoints(int id,
                                              double netAmount) {

        Customer c = findCustomer(id);

        if (netAmount < 0) {
            throw new InvalidPurchaseException(
                    "Invalid net amount!");
        }

        int points = (int) (netAmount / 100);

        c.setLoyaltyPoints(c.getLoyaltyPoints() + points);

        System.out.println("Points Earned: " + points);
    }

    // 9. Make payment
    public static void makePayment(int id,
                                   double paymentAmount) {

        Customer c = findCustomer(id);

        if (paymentAmount <= 0
                || paymentAmount > c.getOutstandingAmount()) {
            throw new InvalidPaymentException(
                    "Invalid payment amount!");
        }

        c.setOutstandingAmount(
                c.getOutstandingAmount() - paymentAmount);

        System.out.println("Payment successful!");
        System.out.println("Remaining Outstanding: Rs. "
                + c.getOutstandingAmount());
    }

    // 10. Search by city
    public static void searchCustomers(String city) {

        boolean found = false;

        for (Customer c : customers.values()) {

            if (c.getCity().equalsIgnoreCase(city)) {
                System.out.println(c);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No customers found in " + city);
        }
    }

    // 11. Display top five customers
    public static void showTopCustomers() {

        List<Customer> list =
                new ArrayList<>(customers.values());

        list.sort(Comparator.comparingDouble(
                Customer::getTotalPurchase).reversed());

        System.out.println("\n--- TOP 5 CUSTOMERS ---");

        for (int i = 0; i < Math.min(5, list.size()); i++) {

            Customer c = list.get(i);

            System.out.println(
                    c.getCustomerId() + " | "
                    + c.getCustomerName() + " | "
                    + c.getCustomerType() + " | Rs. "
                    + c.getTotalPurchase());
        }
    }

    // 12. Redeem loyalty points
    public static void redeemLoyaltyPoints(int id,
                                           double purchaseAmount,
                                           int points) {

        Customer c = findCustomer(id);
        checkActive(c);

        if (purchaseAmount <= 0 || points < 100
                || points % 100 != 0) {
            throw new IllegalArgumentException(
                    "Enter a positive purchase and points "
                    + "in multiples of 100 (minimum 100)!");
        }

        if (points > c.getLoyaltyPoints()) {
            throw new InsufficientLoyaltyPointsException(
                    "Not enough loyalty points!");
        }

        double redemptionDiscount = (points / 100) * 50.0;

        if (redemptionDiscount > purchaseAmount * 0.50) {
            throw new IllegalArgumentException(
                    "Redemption cannot exceed 50% of purchase!");
        }

        c.setLoyaltyPoints(c.getLoyaltyPoints() - points);

        System.out.println("Redemption successful!");
        System.out.println("Discount: Rs. " + redemptionDiscount);
        System.out.println("Remaining Points: "
                + c.getLoyaltyPoints());
        System.out.println("Payable after redemption: Rs. "
                + (purchaseAmount - redemptionDiscount));
    }

    // 13. Deactivate customer
    public static void deactivateCustomer(int id) {

        Customer c = findCustomer(id);
        c.setActive(false);

        System.out.println("Customer deactivated successfully!");
    }

    // 14. Generate reports
    public static void generateReports() {

        System.out.println("\n--- CUSTOMER REPORTS ---");

        Map<String, Integer> cityCount = new TreeMap<>();

        Map<CustomerType, Integer> categoryCount =
                new EnumMap<>(CustomerType.class);

        double totalSales = 0;
        double totalOutstanding = 0;

        for (CustomerType type : CustomerType.values()) {
            categoryCount.put(type, 0);
        }

        for (Customer c : customers.values()) {

            cityCount.merge(c.getCity(), 1, Integer::sum);

            categoryCount.merge(
                    c.getCustomerType(), 1, Integer::sum);

            totalSales += c.getTotalPurchase();
            totalOutstanding += c.getOutstandingAmount();
        }

        System.out.println("\nCity-wise Customer Count:");

        cityCount.forEach((city, count) ->
                System.out.println(city + ": " + count));

        System.out.println("\nCategory-wise Customer Count:");

        categoryCount.forEach((type, count) ->
                System.out.println(type + ": " + count));

        System.out.println("\nTotal Customers: " + customers.size());
        System.out.println("Total Sales: Rs. " + totalSales);
        System.out.println("Total Outstanding: Rs. "
                + totalOutstanding);
    }
}
