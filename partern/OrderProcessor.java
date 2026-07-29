package partern;

import java.util.List;

//OrderProcessor.java - Class vi phạm nhiều nguyên tắc SOLID
public class OrderProcessor {
 private DatabaseConnection dbConnection;
 private EmailService emailService;
 private PaymentGateway paymentGateway;
 
 public OrderProcessor() {
     this.dbConnection = new DatabaseConnection();
     this.emailService = new EmailService();
     this.paymentGateway = new PaymentGateway();
 }
 
 public void processOrder(Order order) {
     // 1. Validate order
     if (order.getItems() == null || order.getItems().isEmpty()) {
         throw new IllegalArgumentException("Order must have items");
     }
     if (order.getCustomer() == null) {
         throw new IllegalArgumentException("Order must have a customer");
     }
     
     // 2. Calculate total
     double total = 0;
     for (Item item : order.getItems()) {
         total += item.getPrice() * item.getQuantity();
     }
     
     // 3. Apply discount based on customer type
     if (order.getCustomer().getType().equals("VIP")) {
         total *= 0.9; // 10% discount
     } else if (order.getCustomer().getType().equals("REGULAR")) {
         total *= 0.95; // 5% discount
     }
     
     // 4. Process payment
     boolean paymentSuccess = paymentGateway.processPayment(order.getCustomer(), total);
     
     if (paymentSuccess) {
         // 5. Save to database
         dbConnection.saveOrder(order);
         
         // 6. Send notification
         if (order.getCustomer().getNotificationPreference().equals("EMAIL")) {
             emailService.sendEmail(order.getCustomer().getEmail(), 
                 "Order Confirmation", 
                 "Your order has been processed successfully.");
         } else if (order.getCustomer().getNotificationPreference().equals("SMS")) {
             // SMS sending logic - NOT IMPLEMENTED
             System.out.println("SMS sending not implemented");
         }
         
         // 7. Generate invoice
         generateInvoice(order, total);
     } else {
         throw new RuntimeException("Payment failed");
     }
 }
 
 private void generateInvoice(Order order, double total) {
     // Complex invoice generation logic
     System.out.println("Generating invoice for order: " + order.getId());
 }
 
 // VI PHẠM: Thêm method mới cho report generation
 public void generateReport(Order order, String reportType) {
     if (reportType.equals("PDF")) {
         // PDF generation logic
         System.out.println("Generating PDF report");
     } else if (reportType.equals("EXCEL")) {
         // Excel generation logic
         System.out.println("Generating Excel report");
     } else if (reportType.equals("CSV")) {
         // CSV generation logic
         System.out.println("Generating CSV report");
     }
 }
}

//Supporting classes
class Order {
 private String id;
 private Customer customer;
 private List<Item> items;
 
 // Getters and setters
 public String getId() { return id; }
 public Customer getCustomer() { return customer; }
 public List<Item> getItems() { return items; }
}

class Customer {
 private String type;
 private String email;
 private String notificationPreference;
 
 // Getters and setters
 public String getType() { return type; }
 public String getEmail() { return email; }
 public String getNotificationPreference() { return notificationPreference; }
}

class Item {
 private String name;
 private double price;
 private int quantity;
 
 // Getters and setters
 public double getPrice() { return price; }
 public int getQuantity() { return quantity; }
}
