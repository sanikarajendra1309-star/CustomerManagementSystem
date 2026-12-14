
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Read integer safely
    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Read decimal safely
    public static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine().trim());

                if (!Double.isFinite(value)) {
                    System.out.println("Enter a valid amount!");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }

    // Read text
    public static String readString(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    // Main menu
    public static void displayMenu() {

        System.out.println("\n=================================");
        System.out.println("   CUSTOMER MANAGEMENT SYSTEM");
        System.out.println("=================================");

        System.out.println("1. Display All Customers");
        System.out.println("2. Search Customer by ID");
        System.out.println("3. Register New Customer");
        System.out.println("4. Update Customer Details");
        System.out.println("5. Process Customer Purchase");
        System.out.println("6. Make Customer Payment");
        System.out.println("7. Calculate Customer Discount");
        System.out.println("8. Redeem Loyalty Points");
        System.out.println("9. Search Customers by City");
        System.out.println("10. Display Top 5 Customers");
        System.out.println("11. Generate Customer Reports");
        System.out.println("12. Deactivate Customer");
        System.out.println("13. Exit Application");

        System.out.println("=================================");
    }

    public static void main(String[] args) {

        // Load sample customers
        CustomerUtility.getCustomers();

        int choice;

        do {

            displayMenu();

            choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        CustomerUtility.showCustomers();
                        break;

                    case 2: {
                        int id = readInt("Enter Customer ID: ");
                        CustomerUtility.showCustomer(id);
                        break;
                    }

                    case 3: {

                        int id = readInt("Enter Customer ID: ");

                        String name =
                                readString("Enter Name: ");

                        String email =
                                readString("Enter Email: ");

                        String mobile =
                                readString("Enter Mobile: ");

                        String city =
                                readString("Enter City: ");

                        double credit =
                                readDouble("Enter Credit Limit: ");

                        Customer customer = new Customer(
                                id, name, email, mobile, city,
                                LocalDate.now(),
                                CustomerType.REGULAR, credit);

                        CustomerUtility.addCustomer(customer);
                        break;
                    }

                    case 4: {

                        int id = readInt("Enter Customer ID: ");

                        String name =
                                readString("Enter New Name: ");

                        String email =
                                readString("Enter New Email: ");

                        String mobile =
                                readString("Enter New Mobile: ");

                        String city =
                                readString("Enter New City: ");

                        CustomerUtility.updateCustomer(
                                id, name, email, mobile, city);

                        break;
                    }

                    case 5: {

                        int id = readInt("Enter Customer ID: ");

                        double amount =
                                readDouble("Enter Purchase Amount: ");

                        System.out.println(
                                "Payment Modes: CASH, UPI, CARD, CREDIT");

                        PaymentMode mode = PaymentMode.valueOf(
                                readString("Enter Payment Mode: ")
                                        .toUpperCase());

                        CustomerUtility.processPurchase(
                                id, amount, mode);

                        break;
                    }

                    case 6: {

                        int id = readInt("Enter Customer ID: ");

                        double amount =
                                readDouble("Enter Payment Amount: ");

                        CustomerUtility.makePayment(id, amount);
                        break;
                    }

                    case 7: {

                        int id = readInt("Enter Customer ID: ");

                        double amount =
                                readDouble("Enter Purchase Amount: ");

                        double discount =
                                CustomerUtility.calculateDiscount(
                                        id, amount);

                        System.out.println(
                                "Discount Amount: Rs. " + discount);

                        System.out.println(
                                "Final Amount: Rs. "
                                + (amount - discount));

                        break;
                    }

                    case 8: {

                        int id = readInt("Enter Customer ID: ");

                        double amount =
                                readDouble("Enter Purchase Amount: ");

                        int points =
                                readInt("Enter Points to Redeem: ");

                        CustomerUtility.redeemLoyaltyPoints(
                                id, amount, points);

                        break;
                    }

                    case 9: {

                        String city =
                                readString("Enter City: ");

                        CustomerUtility.searchCustomers(city);
                        break;
                    }

                    case 10:
                        CustomerUtility.showTopCustomers();
                        break;

                    case 11:
                        CustomerUtility.generateReports();
                        break;

                    case 12: {

                        int id = readInt("Enter Customer ID: ");

                        CustomerUtility.deactivateCustomer(id);
                        break;
                    }

                    case 13:
                        System.out.println(
                                "Thank you for using Customer Management System!");
                        break;

                    default:
                        System.out.println(
                                "Invalid choice! Select 1 to 13.");
                }

            } catch (CustomerUtility.CustomerNotFoundException
                    | CustomerUtility.DuplicateCustomerException
                    | CustomerUtility.InvalidPurchaseException
                    | CustomerUtility.InsufficientCreditException
                    | CustomerUtility.InvalidPaymentException
                    | CustomerUtility.InactiveCustomerException
                    | CustomerUtility.InsufficientLoyaltyPointsException
                    | IllegalArgumentException e) {

                System.out.println("ERROR: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Something went wrong: "
                        + e.getMessage());
            }

        } while (choice != 13);

        sc.close();
    }
}
